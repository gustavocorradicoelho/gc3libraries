package br.com.gc3ti.circuitbreakers;

import java.time.Duration;

public class CircuitBreakerConfig {
    private final int maxFailures;
    private final Duration resetTimeout;

    public CircuitBreakerConfig(int maxFailures, Duration resetTimeout) {
        this.maxFailures = maxFailures;
        this.resetTimeout = resetTimeout;
    }

    public int getMaxFailures() {
        return maxFailures;
    }

    public Duration getResetTimeout() {
        return resetTimeout;
    }
}
