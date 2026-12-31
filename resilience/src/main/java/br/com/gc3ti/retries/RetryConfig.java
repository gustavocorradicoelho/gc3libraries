package br.com.gc3ti.retries;

public class RetryConfig {
    private final int maxAttempts;
    private final long initialDelayMillis;
    private final double multiplier;

    public RetryConfig(int maxAttempts, long initialDelayMillis, double multiplier) {
        this.maxAttempts = maxAttempts;
        this.initialDelayMillis = initialDelayMillis;
        this.multiplier = multiplier;
    }

    public int getMaxAttempts() {
        return maxAttempts;
    }

    public long getInitialDelayMillis() {
        return initialDelayMillis;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public static RetryConfig defaultConfig() {
        return new RetryConfig(3, 1000, 2.0); // 3 tentativas, 1s inicial, dobro a cada falha
    }
}