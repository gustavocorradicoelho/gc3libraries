package br.com.gc3ti.trowables;

import lombok.Getter;

import java.util.HashMap;
import java.util.Map;

@Getter
public class MapperRuntimeException extends RuntimeException {

    @SuppressWarnings({"java:S1165"})
    private transient Map<String, Object> attributes;

    public MapperRuntimeException(String message) {
        super(message);
        this.attributes = null;
    }

    public MapperRuntimeException(String message, Throwable cause) {
        super(message, cause);
        this.attributes = null;
    }

    public MapperRuntimeException(Throwable cause) {
        super(cause);
        this.attributes = null;
    }

    public MapperRuntimeException(String message, Map<String, Object> attributes) {
        super(message);
        this.attributes = attributes;
    }

    public MapperRuntimeException(String message, Throwable cause, Map<String, Object> attributes) {
        super(message, cause);
        this.attributes = attributes;
    }

    public MapperRuntimeException(Throwable cause, Map<String, Object> attributes) {
        super(cause);
        this.attributes = attributes;
    }

    public void add(String key, Object value) {
        if (this.attributes == null) {
            this.attributes = new HashMap<>();
        }
        this.attributes.putIfAbsent(key, value);
    }

    public void addAll(Map<String, Object> values) {
        if (this.attributes == null) {
            this.attributes = new HashMap<>();
        }
        this.attributes.putAll(values);
    }

    public void clear() {
        this.attributes = null;
    }
}
