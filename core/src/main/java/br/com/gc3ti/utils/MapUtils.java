package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class MapUtils {

    /**
     *
     * @param map
     * @return
     */
    public static boolean isNullOrEmpty(Map<?, ?> map) {
        return map == null || map.isEmpty();
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean notNullOrEmpty(Map<?, ?> map) {
        return map != null && !map.isEmpty();
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean allValuesNull(Map<?, ?> map) {
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry != null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean someValuesNull(Map<?, ?> map) {
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     *
     * @param map
     * @return
     */
    public static int howManyEntrysNulls(Map<?, ?> map) {
        int result = 0;
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null) {
                    result++;
                }
            }
        }
        return result;
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean someKeysNull(Map<?, ?> map) {
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null || entry.getKey() == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     *
     * @param map
     * @return
     */
    public static int howManyKeysNull(Map<?, ?> map) {
        int result = 0;
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null || entry.getKey() == null) {
                    result++;
                }
            }
        }
        return result;
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean valuesNotNull(Map<?, ?> map) {
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     *
     * @param map
     * @return
     */
    public static boolean keysNotNull(Map<?, ?> map) {
        if (notNullOrEmpty(map)) {
            for (Map.Entry<?, ?> entry : map.entrySet()) {
                if (entry == null || entry.getKey() == null) {
                    return false;
                }
            }
        }
        return true;
    }

    /**
     *
     * @param map
     * @return
     */
    public static int safeSize(Map<?, ?> map) {
        return notNullOrEmpty(map) ? map.size() : 0;
    }

    /**
     *
     * @param map
     * @param <K>
     * @param <V>
     * @return
     */
    public static <K, V> Map<K, V> removeNulls(Map<K, V> map) {
        if (notNullOrEmpty(map)) {
            return map.entrySet().stream().filter(Objects::nonNull).filter(entry -> entry.getKey() != null)
                    .collect(Collectors.toMap(Map.Entry::getKey, Map.Entry::getValue));
        }
        return map;
    }
}
