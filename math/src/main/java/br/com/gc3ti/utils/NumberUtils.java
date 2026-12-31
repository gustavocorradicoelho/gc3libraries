package br.com.gc3ti.utils;

import br.com.gc3ti.throwables.NumberConversionException;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class NumberUtils {

    /**
     * passa qualquer tipo de Number para BitInteger
     * OBS: caso seja um double, float ou BigDecimal retorna o valor inteiro apenas
     *
     * @param number
     * @return
     */
    public static BigInteger toBigInteger(Number number) {
        if (number == null) {
            return null;
        }
        if (number instanceof BigInteger bigInteger) {
            return bigInteger;
        } else {
            return BigInteger.valueOf(number.longValue());
        }
    }

    /**
     *
     * @param number
     * @return
     */
    public static BigDecimal toBigDecimal(Number number) {
        if (number == null) {
            return null;
        }
        if (number instanceof BigDecimal bigDecimal) {
            return bigDecimal;
        } else {
            return BigDecimal.valueOf(number.doubleValue());
        }
    }

    /**
     *
     * @param value
     * @param min
     * @param max
     * @return
     */
    public static boolean isBetween(Number value, Number min, Number max) {
        if (value == null || min == null || max == null) {
            return false;
        }
        BigDecimal v = toBigDecimal(value);
        BigDecimal minVal = toBigDecimal(min);
        BigDecimal maxVal = toBigDecimal(max);
        return v.compareTo(minVal) >= 0 && v.compareTo(maxVal) <= 0;
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @param minValue
     * @param maxValue
     * @param <T>
     * @return
     * @throws NumberConversionException
     */
    private static <T extends Number> Number evaluateStr(String str, T defaultValue, T minValue, T maxValue)
            throws NumberConversionException {
        try {
            if (str == null || str.isBlank()) {
                throw new NumberConversionException(defaultValue);
            }
            if (!str.matches("[+-]?\\d+(\\.\\d+)?")) {
                throw new NumberConversionException(defaultValue);
            }
            BigDecimal eval = new BigDecimal(str);
            if (minValue == null || maxValue == null) {
                return eval;
            }
            if (eval.compareTo(toBigDecimal(minValue)) < 0 ||
                    eval.compareTo(toBigDecimal(maxValue)) > 0) {
                return defaultValue;
            }
            return eval;
        } catch (NumberConversionException e) {
            return e.getNumber();
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static Byte safeParseByte(String str, byte defaultValue) {
        return evaluateStr(str, defaultValue, Byte.MIN_VALUE, Byte.MAX_VALUE).byteValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static short safeParseShort(String str, short defaultValue) {
        return evaluateStr(str, defaultValue, Short.MIN_VALUE, Short.MAX_VALUE).shortValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static int safeParseInt(String str, int defaultValue) {
        return evaluateStr(str, defaultValue, Integer.MIN_VALUE, Integer.MAX_VALUE).intValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static long safeParseLong(String str, long defaultValue) {
        return evaluateStr(str, defaultValue, Long.MIN_VALUE, Long.MAX_VALUE).longValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static float safeParseFloat(String str, float defaultValue) {
        return evaluateStr(str, defaultValue, Float.MIN_VALUE, Float.MAX_VALUE).floatValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static double safeParseDouble(String str, double defaultValue) {
        return evaluateStr(str, defaultValue, Double.MIN_VALUE, Double.MAX_VALUE).doubleValue();
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static BigInteger safeParseBigInteger(String str, BigInteger defaultValue) {
        return (BigInteger) evaluateStr(str, defaultValue, null, null);
    }

    /**
     *
     * @param str
     * @param defaultValue
     * @return
     */
    public static BigDecimal safeParseBigDecimal(String str, BigDecimal defaultValue) {
        return (BigDecimal) evaluateStr(str, defaultValue, null, null);
    }

    /**
     *
     * @param value
     * @param scale
     * @return
     */
    public static double round(double value, int scale) {
        if (scale < 0) {
            throw new IllegalArgumentException("Scale deve ser >= 0");
        }
        BigDecimal bd = BigDecimal.valueOf(value);
        bd = bd.setScale(scale, RoundingMode.HALF_UP);
        return bd.doubleValue();
    }

}
