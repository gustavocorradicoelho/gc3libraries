package br.com.gc3ti.utils;

import br.com.gc3ti.dtos.PBKDF2WithHmacSHA256DTO;
import br.com.gc3ti.trowables.CustomRuntimeException;
import jakarta.validation.constraints.NotNull;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.spec.InvalidKeySpecException;
import java.util.Base64;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class SecurityUtils {

    /**
     *
     * @param str
     * @return
     */
    public static String toBase64(String str) {
        if (str == null) return null;
        return Base64.getEncoder().encodeToString(str.getBytes());
    }

    /**
     *
     * @param str
     * @return
     */
    public static String decodeBase64(String str) {
        if (str == null) return null;
        return new String(Base64.getDecoder().decode(str));
    }

    /**
     *
     * @param str
     * @return
     */
    public static String toSHA256(String str) {
        if (str == null) return null;
        String result = null;
        try {
            byte[] hashBytes = MessageDigest.getInstance("SHA-256").digest(str.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            result = hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    /**
     *
     * @param strSHA256
     * @param original
     * @return
     */
    public static boolean compareToSHA256(String strSHA256, String original) {
        if (strSHA256 == null || original == null) return false;
        return toSHA256(original).equals(strSHA256);
    }

    /**
     *
     * @param str
     * @return
     */
    public static String toSHA512(String str) {
        if (str == null) return null;
        String result = null;
        try {
            byte[] hashBytes = MessageDigest.getInstance("SHA-512").digest(str.getBytes());
            StringBuilder hexString = new StringBuilder();
            for (byte b : hashBytes) {
                String hex = Integer.toHexString(0xff & b);
                if (hex.length() == 1) hexString.append('0');
                hexString.append(hex);
            }
            result = hexString.toString();
        } catch (NoSuchAlgorithmException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    /**
     *
     * @param strSHA512
     * @param original
     * @return
     */
    public static boolean compareToSHA512(String strSHA512, String original) {
        if (strSHA512 == null || original == null) return false;
        return toSHA512(original).equals(strSHA512);
    }

    /**
     *
     * @param str
     * @return
     */
    public static String toBCrypt(String str) {
        return toBCrypt(str, -1);
    }

    /**
     *
     * @param str
     * @param strength >= 4 || <= 31, 10 is default value, if -1 then assume default value
     * @return
     */
    public static String toBCrypt(String str, int strength) {
        if (str == null) return null;
        String result = null;
        try {
            if (str.getBytes().length > 72) {
                throw new CustomRuntimeException("String to be encrypted is too big. This can only has 72 bytes");
            }
            result = new BCryptPasswordEncoder(strength).encode(str);
        } catch (RuntimeException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    /**
     *
     * @param password
     * @param generatedHash
     * @return
     */
    public static boolean compareBCrypt(String password, String generatedHash) {
        return compareBCrypt(password, generatedHash, -1);
    }

    /**
     *
     * @param password
     * @param generatedHash
     * @param strength
     * @return
     */
    public static boolean compareBCrypt(String password, String generatedHash, int strength) {
        if (password == null) return false;
        boolean result = false;
        try {
            if (generatedHash == null || generatedHash.isEmpty()) {
                throw new CustomRuntimeException("Param generatedHash can not be null or empty!");
            }
            String encodedString = new BCryptPasswordEncoder(strength).encode(password);
            return generatedHash.equals(encodedString);
        } catch (RuntimeException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    /**
     *
     * @param str
     * @return
     */
    public static PBKDF2WithHmacSHA256DTO toPBKDF2WithHmacSHA256(String str) {
        if (str == null) return null;
        PBKDF2WithHmacSHA256DTO result = null;
        try {
            byte[] salt = new byte[16];
            SecureRandom random = RandomUtils.getRandom();
            random.nextBytes(salt);

            PBEKeySpec spec = new PBEKeySpec(str.toCharArray(), salt, 65536, 256);
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = skf.generateSecret(spec).getEncoded();

            result = PBKDF2WithHmacSHA256DTO.builder()
                    .password(str)
                    .saltBase64(Base64.getEncoder().encodeToString(salt))
                    .generatedHashBase64(Base64.getEncoder().encodeToString(hash))
                    .build();

        } catch (RuntimeException | NoSuchAlgorithmException | InvalidKeySpecException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }

    /**
     *
     * @param dto
     * @return
     */
    public static boolean comparePBKDF2WithHmacSHA256(@NotNull PBKDF2WithHmacSHA256DTO dto) {
        return comparePBKDF2WithHmacSHA256(dto.getPassword(), dto.getSaltBase64(), dto.getGeneratedHashBase64());
    }

    /**
     *
     * @param senha
     * @param saltBase64
     * @param generatedHashBase64
     * @return
     */
    public static boolean comparePBKDF2WithHmacSHA256(String senha, String saltBase64, String generatedHashBase64) {
        if (senha == null || senha.isEmpty()) return false;
        boolean result = false;
        try {
            if (saltBase64 == null || saltBase64.isEmpty()) {
                throw new CustomRuntimeException("Param saltBase64 can not be null or empty!");
            }
            if (generatedHashBase64 == null || generatedHashBase64.isEmpty()) {
                throw new CustomRuntimeException("Param generatedHashBase64 can not be null or empty!");
            }
            byte[] salt = Base64.getDecoder().decode(saltBase64);
            PBEKeySpec spec = new PBEKeySpec(senha.toCharArray(), salt, 65536, 256);
            SecretKeyFactory skf = SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256");
            byte[] hash = skf.generateSecret(spec).getEncoded();

            String novoHash = Base64.getEncoder().encodeToString(hash);
            result = novoHash.equals(generatedHashBase64);

        } catch (NoSuchAlgorithmException | InvalidKeySpecException | CustomRuntimeException e) {
            log.error(e.getMessage(), e);
        }
        return result;
    }
}
