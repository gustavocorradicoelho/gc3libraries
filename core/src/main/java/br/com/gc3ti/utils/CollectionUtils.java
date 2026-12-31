package br.com.gc3ti.utils;

import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class CollectionUtils {

    /**
     *
     * @param collection
     * @return
     */
    public static boolean isNullOrEmpty(Collection<?> collection) {
        return collection == null || collection.isEmpty();
    }

    /**
     *
     * @param collection
     * @return
     */
    public static boolean notNullOrEmpty(Collection<?> collection) {
        return collection != null && !collection.isEmpty();
    }

    /**
     *
     * @param collection
     * @return
     */
    public static boolean allValuesNull(Collection<?> collection) {
        if (notNullOrEmpty(collection)) {
            for (Object value : collection) {
                if (value != null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     *
     * @param collection
     * @return
     */
    public static boolean someValuesNull(Collection<?> collection) {
        if (notNullOrEmpty(collection)) {
            for (Object value : collection) {
                if (value == null) {
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * verifica quantos itens nulos tem na coleção se existir, ou 0 se ela estiver nula ou vazia
     *
     * @param collection
     * @return
     */
    public static int howManyValuesNull(Collection<?> collection) {
        int result = 0;
        if (notNullOrEmpty(collection)) {
            for (Object value : collection) {
                if (value == null) {
                    result++;
                }
            }
        }
        return result;
    }

    /**
     *
     * @param collection
     * @return
     */
    public static boolean valuesNotNull(Collection<?> collection) {
        return notNullOrEmpty(collection) && collection.stream().allMatch(Objects::nonNull);
    }

    /**
     *
     * @param collection
     * @return
     */
    public static int safeSize(Collection<?> collection) {
        return notNullOrEmpty(collection) ? collection.size() : 0;
    }

    /**
     *
     * @param collection
     * @param keyExtractor
     * @param <T>
     * @param <K>
     * @return
     */
    public static <T, K> Collection<T> distinctByKey(Collection<T> collection,
                                                     Function<? super T, ? extends K> keyExtractor) {
        return collection.stream().collect(
                        Collectors.toMap(keyExtractor, Function.identity(), (existing, replacement) -> existing))
                .values();
    }

    /**
     * Divide uma lista em blocos de tamanho fixo.
     *
     * @param list
     * @param size
     * @param <T>
     * @return
     */
    public static <T> List<List<T>> chunk(List<T> list, int size) {
        if (list == null || size <= 0) {
            return Collections.emptyList();
        }
        List<List<T>> chunks = new ArrayList<>();
        for (int i = 0; i < list.size(); i += size) {
            chunks.add(list.subList(i, Math.min(i + size, list.size())));
        }
        return chunks;
    }

    /**
     * Achata listas aninhadas em uma única lista.
     *
     * @param nested
     * @param <T>
     * @return
     */
    public static <T> List<T> flatten(List<List<T>> nested) {
        if (nested == null) {
            return Collections.emptyList();
        }
        return nested.stream()
                .filter(Objects::nonNull)
                .flatMap(List::stream)
                .collect(Collectors.toList());
    }

    /**
     * Gira elementos da lista para a direita (ou esquerda se negativo).
     *
     * @param list
     * @param positions
     * @param <T>
     * @return
     */
    public static <T> List<T> rotate(List<T> list, int positions) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        int size = list.size();
        int shift = ((positions % size) + size) % size; // normaliza
        List<T> rotated = new ArrayList<>(list.subList(size - shift, size));
        rotated.addAll(list.subList(0, size - shift));
        return rotated;
    }

    /**
     *
     * @param list
     * @param <T>
     * @return
     */
    public static <T> List<T> removeNulls(List<T> list) {
        if (list == null || list.isEmpty()) {
            return Collections.emptyList();
        }
        List<T> result = new ArrayList<>();
        for (T item : list) {
            if (item != null) {
                result.add(item);
            }
        }
        return result;
    }

}
