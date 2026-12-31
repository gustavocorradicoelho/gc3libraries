package br.com.gc3ti.enums;

import java.util.EnumSet;

public enum ELoggerMode {

    INLINE,

    BLOCK,

    BREAKLINE,

    DISABLE;

    public static EnumSet<ELoggerMode> getReflectLogModes() {
        return EnumSet.of(INLINE, BLOCK, BREAKLINE, DISABLE);
    }
}
