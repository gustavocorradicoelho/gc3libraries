package br.com.gc3ti.suppliers;

@FunctionalInterface
public interface CheckedSupplier<T> {
    T get() throws Exception;
}
