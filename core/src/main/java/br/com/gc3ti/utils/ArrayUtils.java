package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ArrayUtils {

    /**
     * verifica se o array é nulo ou está vazio
     *
     * @param array
     * @return
     */
    public static boolean isNullOrEmpty(Object[] array) {
        return array == null || array.length == 0;
    }

    /**
     * o array é não nulo e nem está vazio
     *
     * @param array
     * @return
     */
    public static boolean notNullOrEmpty(Object[] array) {
        return array != null && array.length > 0;
    }

    /**
     * aqui o array existe mas todos os valores são nulos
     *
     * @param array
     * @return
     */
    public static boolean allValuesNull(Object[] array) {
        if (notNullOrEmpty(array)) {
            for (Object o : array) {
                if (o != null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * aqui o array existe e tem pelo menos um valor nulo dentro dele
     *
     * @param array
     * @return
     */
    public static boolean someValuesNull(Object[] array) {
        if (notNullOrEmpty(array)) {
            for (Object o : array) {
                if (o == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * verifica quantos itens nulos tem no array se existir, ou 0 se ele estiver nulo ou vazio
     *
     * @param array
     * @return
     */
    public static int howManyValuesNull(Object[] array) {
        int result = 0;
        if (notNullOrEmpty(array)) {
            for (Object value : array) {
                if (value == null) {
                    result++;
                }
            }
        }
        return result;
    }

    /**
     * aqui o array existe e nenhum valor dentro dele é nulo
     *
     * @param array
     * @return
     */
    public static boolean valuesNotNull(Object[] array) {
        if (notNullOrEmpty(array)) {
            for (Object o : array) {
                if (o == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     * rtorna o tamanho do array se ele existir, do contrário retorna 0
     *
     * @param array
     * @return
     */
    public static int safeSize(Object[] array) {
        return notNullOrEmpty(array) ? array.length : 0;
    }

    /**
     * retorna uma copia do array sem os valores nulos
     *
     * @param array
     * @return
     */
    public static Object[] removeNulls(Object[] array) {
        List<Object> result = new ArrayList<>();
        if (notNullOrEmpty(array)) {
            for (Object o : array) {
                if (o != null) {
                    result.add(o);
                }
            }
        }
        return result.toArray();
    }
}
