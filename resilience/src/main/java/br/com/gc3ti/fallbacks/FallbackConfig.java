package br.com.gc3ti.fallbacks;

public class FallbackConfig {
    private final boolean logFailures;

    public FallbackConfig(boolean logFailures) {
        this.logFailures = logFailures;
    }

    public boolean isLogFailures() {
        return logFailures;
    }

    public static FallbackConfig defaultConfig() {
        return new FallbackConfig(true);
    }
}