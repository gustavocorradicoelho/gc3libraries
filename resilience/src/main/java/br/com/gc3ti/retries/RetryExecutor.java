package br.com.gc3ti.retries;

import br.com.gc3ti.suppliers.CheckedSupplier;

import java.util.concurrent.CompletableFuture;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class RetryExecutor {

    private final ScheduledExecutorService scheduler = Executors.newScheduledThreadPool(1);
    private final RetryConfig config;

    public RetryExecutor(RetryConfig config) {
        this.config = config;
    }

    public <T> CompletableFuture<T> executeAsync(CheckedSupplier<T> supplier) {
        CompletableFuture<T> future = new CompletableFuture<>();
        attempt(supplier, future, 1, config.getInitialDelayMillis());
        return future;
    }

    private <T> void attempt(CheckedSupplier<T> supplier, CompletableFuture<T> future, int attempt, long delay) {
        scheduler.submit(() -> {
            try {
                T result = supplier.get();
                future.complete(result);
            } catch (Exception e) {
                if (attempt >= config.getMaxAttempts()) {
                    future.completeExceptionally(new RuntimeException("Fail after " + attempt + " tries", e));
                } else {
                    scheduler.schedule(() -> attempt(supplier, future, attempt + 1, (long) (delay * config.getMultiplier())),
                            delay, TimeUnit.MILLISECONDS);
                }
            }
        });
    }
}