package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import java.text.Normalizer;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class StringUils {

    /**
     *
     * @param str
     * @return
     */
    public static boolean isNullOrEmpty(String str) {
        return str == null || str.trim().isEmpty();
    }

    /**
     *
     * @param str
     * @return
     */
    public static boolean notNullOrEmpty(String str) {
        return str != null && !str.trim().isEmpty();
    }

    /**
     *
     * @param str
     * @return
     */
    public static int safeSize(String str) {
        return notNullOrEmpty(str) ? str.length() : 0;
    }

    /**
     * Remove acentos de uma string.
     *
     * @param s
     * @return
     */
    public static String removeAccents(String s) {
        if (s == null) return null;
        return Normalizer.normalize(s, Normalizer.Form.NFD)
                .replaceAll("\\p{M}", "");
    }

    /**
     * Verifica se a string é um palíndromo.
     *
     * @param s
     * @return
     */
    public static boolean isPalindrome(String s) {
        if (s == null) return false;
        String clean = s.replaceAll("\\s+", "").toLowerCase();
        return new StringBuilder(clean).reverse().toString().equals(clean);
    }

    /**
     * Transforma a string em slug para URLs.
     * Exemplo: "Olá Mundo!" -> "ola-mundo"
     *
     * @param s
     * @return
     */
    public static String slugify(String s) {
        if (s == null) return null;
        String noAccents = removeAccents(s);
        return noAccents.toLowerCase()
                .replaceAll("[^a-z0-9\\s-]", "") // remove caracteres especiais
                .trim()
                .replaceAll("\\s+", "-");        // troca espaços por hífen
    }

    /**
     * Conta quantas vezes um trecho aparece na string.
     *
     * @param s
     * @param sub
     * @return
     */
    public static int countOccurrences(String s, String sub) {
        if (s == null || sub == null || sub.isEmpty()) return 0;
        int count = 0;
        int idx = 0;
        while ((idx = s.indexOf(sub, idx)) != -1) {
            count++;
            idx += sub.length();
        }
        return count;
    }

}
