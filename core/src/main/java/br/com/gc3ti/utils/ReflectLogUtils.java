package br.com.gc3ti.utils;

import br.com.gc3ti.enums.ELoggerMode;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;

import java.lang.reflect.Method;
import java.lang.reflect.Parameter;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Optional;

@NoArgsConstructor(access = AccessLevel.PRIVATE)
public final class ReflectLogUtils {

    private static final StackWalker walker =
            StackWalker.getInstance(StackWalker.Option.RETAIN_CLASS_REFERENCE);

    /**
     *
     * @return
     */
    public static StackWalker.StackFrame getCallerFrame() {
        return walker.walk(frames -> frames.skip(1).findFirst().orElseThrow());
    }

    /**
     *
     * @return
     */
    public static String getMethodName() {
        return walker.walk(frames -> {
            Optional<StackWalker.StackFrame> opt = frames.skip(1).findFirst();
            return opt.isPresent() ? opt.get().getMethodName() : "Method not found";
        });
    }

    /**
     *
     * @return
     */
    public static String getClassName() {
        return walker.walk(frames -> {
            Optional<StackWalker.StackFrame> opt = frames.skip(1).findFirst();
            return opt.isPresent() ? opt.get().getClassName() : "Class not found";
        });
    }

    /**
     *
     * @return
     */
    public static String getClassAndMethodName() {
        return walker.walk(frames -> {
            Optional<StackWalker.StackFrame> opt = frames.skip(1).findFirst();
            return opt.map(stackFrame -> stackFrame.getClassName() + "." + stackFrame.getMethodName())
                    .orElse("Class and Method not found");
        });
    }

    /**
     *
     * @param args
     * @return
     */
    public static String getClassAndMethodNameWithParams(Object... args) {
        try {
            StackWalker.StackFrame frame = walker.walk(frames -> {
                Optional<StackWalker.StackFrame> opt = frames.skip(1).findFirst();
                return opt.orElseThrow();
            });
            String classAndMethodName = frame.getClassName() + "." + frame.getMethodName();
            String values = Arrays.toString(args);

            String expectedParams = getExpectedParameterNames(frame.getDeclaringClass(), frame.getMethodName());

            return formatResult(classAndMethodName, expectedParams, values);
        } catch (NoSuchElementException e) {
            return e.getMessage();
        }
    }

    /**
     *
     * @param classRef
     * @param methodName
     * @return
     */
    public static String getExpectedParameterNames(Class<?> classRef, String methodName) {
        try {
            Method method = Arrays.stream(classRef.getDeclaredMethods())
                    .filter(m -> m.getName().equals(methodName))
                    .findFirst()
                    .orElse(null);

            if (method == null) {
                return "No method found: " + methodName;
            }

            Parameter[] params = method.getParameters();
            StringBuilder sb = new StringBuilder();
            if (params != null && params.length > 0) {
                sb.append("(").append(breakLine());
                for (int i = 0; i < params.length; i++) {
                    sb.append(params[i].getType().getSimpleName()).append(" ").append(params[i].getName());
                    if (i < params.length - 1) {
                        sb.append(", ").append(breakLine());
                    }
                }
                sb.append(breakLine()).append(")");
            }
            return sb.toString();
        } catch (Exception e) {
            return "Error retrieving parameters: " + e.getMessage();
        }
    }

    /**
     *
     * @param classAndMethodName
     * @param expectedParams
     * @param values
     * @return
     */
    private static String formatResult(String classAndMethodName, String expectedParams, String values) {
        String result = "Call " + classAndMethodName + expectedParams;
        if (values != null) {
            result += breakLine() + " with " + values;
        }
        return result;
    }

    /**
     *
     * @return
     */
    private static String breakLine() {
        return ELoggerMode.BREAKLINE == LoggerConfigs.getReflectLogMode() ? System.lineSeparator() : "";
    }
}
