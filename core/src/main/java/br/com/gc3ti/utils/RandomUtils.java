package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.security.SecureRandom;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class RandomUtils {

    private static final SecureRandom rdn = new SecureRandom();

    public static SecureRandom getRandom() {
        return rdn;
    }

    public static byte nextByte() {
        return (byte) rdn.nextInt(Byte.MAX_VALUE);
    }

    public static byte nextByte(byte n) {
        int min = Math.min(n, Byte.MAX_VALUE);
        return (byte) rdn.nextInt(min);
    }

    public static short nextShort() {
        return (short) rdn.nextInt(Short.MAX_VALUE);
    }

    public static short nextShort(short n) {
        int min = Math.min(n, Short.MAX_VALUE);
        return (short) rdn.nextInt(min);
    }

    public static int nextInt() {
        return rdn.nextInt();
    }

    public static int nextInt(int n) {
        return rdn.nextInt(n);
    }

    public static Long nextLong() {
        return rdn.nextLong();
    }

    public static Long nextLong(long n) {
        return rdn.nextLong(n);
    }

    public static Float nextFloat() {
        return rdn.nextFloat();
    }

    public static Float nextFloat(float n) {
        return rdn.nextFloat(n);
    }

    public static Double nextDouble() {
        return rdn.nextDouble();
    }

    public static Double nextDouble(double n) {
        return rdn.nextDouble(n);
    }
}
