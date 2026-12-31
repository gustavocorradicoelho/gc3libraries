package br.com.gc3ti.circuitbreakers;

import br.com.gc3ti.throwables.CircuitBreakerException;

import java.time.Duration;
import java.time.Instant;
import java.util.function.Supplier;

public class CircuitBreaker {
    private final int maxFailures;
    private final Duration resetTimeout;
    private int failureCount = 0;
    private State state = State.CLOSED;
    private Instant lastFailureTime;

    public CircuitBreaker(CircuitBreakerConfig config) {
        this.maxFailures = config.getMaxFailures();
        this.resetTimeout = config.getResetTimeout();
    }

    public synchronized <T> T execute(Supplier<T> supplier) {
        if (!allowRequest()) {
            throw new CircuitBreakerException("Circuito aberto: chamada bloqueada!");
        }

        try {
            T result = supplier.get();
            recordSuccess();
            return result;
        } catch (Exception e) {
            recordFailure();
            throw e;
        }
    }

    private boolean allowRequest() {
        if (state == State.OPEN) {
            if (Instant.now().isAfter(lastFailureTime.plus(resetTimeout))) {
                state = State.HALF_OPEN;
                return true;
            }
            return false;
        }
        return true;
    }

    private void recordSuccess() {
        state = State.CLOSED;
        failureCount = 0;
    }

    private void recordFailure() {
        failureCount++;
        lastFailureTime = Instant.now();
        if (failureCount >= maxFailures) {
            state = State.OPEN;
        }
    }

    public State getState() {
        return state;
    }

    public enum State {CLOSED, OPEN, HALF_OPEN}
}
