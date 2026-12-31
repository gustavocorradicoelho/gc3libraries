package br.com.gc3ti.lists;

import br.com.gc3ti.utils.RandomUtils;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Stream;

public class CircularList<E> extends LinkedList<E> {

    private int headIndex = 0;

    private int normalizedIndex(int index) {
        if (isEmpty()) {
            throw new IndexOutOfBoundsException("Lista vazia");
        }
        // Normaliza o índice para o intervalo [0, size-1]
        return ((index % size()) + size()) % size();
    }

    public E getCircular(int index) {
        return get(normalizedIndex(index));
    }

    public E setCircular(int index, E element) {
        return set(normalizedIndex(index), element);
    }

    public E removeCircular(int index) {
        return remove(normalizedIndex(index));
    }

    public E getHead() {
        return get(headIndex);
    }

    public E getTail() {
        return get(normalizedIndex(headIndex - 1));
    }

    public void rotateFoward() {
        headIndex = normalizedIndex(headIndex + 1);
    }

    public void rotateBackward() {
        headIndex = normalizedIndex(headIndex - 1);
    }

    public E next() {
        int idx = normalizedIndex(headIndex + 1);
        headIndex = idx;
        return get(idx);
    }

    public E previous() {
        int idx = normalizedIndex(headIndex - 1);
        headIndex = idx;
        return get(idx);
    }

    public E skip(int n) {
        int idx = normalizedIndex(RandomUtils.nextInt(n));
        headIndex = idx;
        return get(idx);
    }

    public Iterator<E> circularIterator() {
        return new Iterator<E>() {
            private int currentIndex = 0;

            @Override
            public boolean hasNext() {
                return !isEmpty(); // sempre há próximo se não estiver vazia
            }

            @Override
            public E next() {
                if (isEmpty()) {
                    throw new NoSuchElementException("Lista vazia");
                }
                E element = get(normalizedIndex(currentIndex));
                currentIndex++;
                return element;
            }
        };
    }

    public Stream<E> circularStream() {
        if (isEmpty()) {
            return Stream.empty();
        }
        final AtomicInteger index = new AtomicInteger(0);
        return Stream.generate(() -> {
            int i = normalizedIndex(index.getAndIncrement());
            return get(i);
        });
    }


}
