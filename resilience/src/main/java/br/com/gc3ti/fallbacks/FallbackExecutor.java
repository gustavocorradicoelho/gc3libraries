package br.com.gc3ti.fallbacks;

import br.com.gc3ti.suppliers.CheckedSupplier;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public class FallbackExecutor {

    private final FallbackConfig config;

    /**
     *
     * @param config
     */
    public FallbackExecutor(FallbackConfig config) {
        this.config = config;
    }

    /**
     *
     * @param primary
     * @param fallback
     * @param <T>
     * @return
     */
    public <T> T execute(CheckedSupplier<T> primary, CheckedSupplier<T> fallback) {
        try {
            return primary.get();
        } catch (Exception e) {
            if (config.isLogFailures()) {
                log.error("Fail on main service: " + e.getMessage(), e);
            }
            return executeFallback(fallback);
        }
    }

    /**
     *
     * @param fallback
     * @param <T>
     * @return
     */
    private <T> T executeFallback(CheckedSupplier<T> fallback) {
        try {
            return fallback.get();
        } catch (Exception e) {
            log.error("Fail on fallback too: " + e.getMessage(), e);
        }
        return null;
    }
}