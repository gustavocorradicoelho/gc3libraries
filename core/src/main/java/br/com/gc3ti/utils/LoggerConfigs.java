package br.com.gc3ti.utils;

import br.com.gc3ti.enums.ELoggerMode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@NoArgsConstructor
public final class LoggerConfigs {

    @Getter
    private static ELoggerMode reflectLogMode;

    @Getter
    private static ELoggerMode logMode;

    /**
     *
     * @param mode
     */
    @Value("${logger.configs.reflect.log.mode:INLINE}")
    private void setReflectLogMode(ELoggerMode mode) {
        reflectLogMode = ELoggerMode.getReflectLogModes().contains(mode) ? mode : ELoggerMode.INLINE;
    }

    /**
     *
     * @param mode
     */
    @Value("${logger.configs.log.mode:BLOCK}")
    private void setLogMode(ELoggerMode mode) {
        logMode = mode;
    }


}
