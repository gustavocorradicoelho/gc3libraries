package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.RoundingMode;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MathUtils {

    /**
     *
     * @param values
     * @return
     */
    public static BigDecimal add(Number... values) {
        if (values == null || values.length == 0) {
            throw new IllegalArgumentException("Values must not be null");
        }
        BigDecimal result = BigDecimal.ZERO;
        for (Number value : values) {
            if (value != null) {
                BigDecimal baluebd = NumberUtils.toBigDecimal(value);
                result = result.add(baluebd);
            }
        }
        return result;
    }

    /**
     *
     * @param number1
     * @param number2
     * @return
     */
    public static BigDecimal subtract(Number number1, Number number2) {
        if (number1 == null || number2 == null) {
            throw new IllegalArgumentException("Cannot subtract null values");
        }
        BigDecimal number1bd = NumberUtils.toBigDecimal(number1);
        BigDecimal number2bd = NumberUtils.toBigDecimal(number2);
        return number1bd.subtract(number2bd);
    }

    /**
     *
     * @param number1
     * @param number2
     * @return
     */
    public static BigDecimal multiply(Number number1, Number number2) {
        if (number1 == null || number2 == null) {
            throw new IllegalArgumentException("Cannot multiply null values");
        }
        BigDecimal number1bd = NumberUtils.toBigDecimal(number1);
        BigDecimal number2bd = NumberUtils.toBigDecimal(number2);
        return number1bd.multiply(number2bd);
    }

    /**
     *
     * @param number1
     * @param number2
     * @return
     */
    public static BigDecimal divide(Number number1, Number number2) {
        if (number1 == null || number2 == null) {
            throw new IllegalArgumentException("Cannot divide null values");
        }
        BigDecimal number1bd = NumberUtils.toBigDecimal(number1);
        BigDecimal number2bd = NumberUtils.toBigDecimal(number2);
        if (number2.intValue() == 0) {
            if (number1bd.signum() >= 0) {
                return NumberUtils.toBigDecimal(Double.POSITIVE_INFINITY);
            } else if (number2bd.signum() < 0) {
                return NumberUtils.toBigDecimal(Double.NEGATIVE_INFINITY);
            }
        }
        return number1bd.divide(number2bd, RoundingMode.HALF_UP);
    }
}
