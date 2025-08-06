package fr.eletutour.asgard.heimdall.aspect;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.stream.Collectors;

public abstract class AbstractLoggingAspect {
    protected final Logger logger = LoggerFactory.getLogger(getClass());
    protected final ObjectMapper objectMapper = new ObjectMapper();

    private final String annotationType;
    private final String entryMessage;
    private final String exitMessage;
    private final String errorMessage;

    protected AbstractLoggingAspect(String annotationType, String entryMessage, String exitMessage, String errorMessage) {
        this.annotationType = annotationType;
        this.entryMessage = entryMessage;
        this.exitMessage = exitMessage;
        this.errorMessage = errorMessage;
    }

    protected Object logMethod(ProceedingJoinPoint joinPoint) throws Throwable {
        String methodName = joinPoint.getSignature().getName();
        String className = joinPoint.getTarget().getClass().getSimpleName();
        String parameters = formatParameters(joinPoint);

        logEntry(methodName, className, parameters);

        try {
            Object result = joinPoint.proceed();
            String resultString = formatResult(result);
            logExit(methodName, className, resultString);
            return result;
        } catch (Exception e) {
            logError(methodName, className, e);
            throw e;
        }
    }

    private String formatParameters(ProceedingJoinPoint joinPoint) {
        MethodSignature signature = (MethodSignature) joinPoint.getSignature();
        Method method = signature.getMethod();
        Object[] args = joinPoint.getArgs();

        return Arrays.stream(args)
            .map(arg -> {
                try {
                    return objectMapper.writeValueAsString(arg);
                } catch (Exception e) {
                    return "[Serialization Error: " + e.getMessage() + "]";
                }
            })
            .collect(Collectors.joining(", "));
    }



    private String formatResult(Object result) {
        try {
            if (result == null) {
                return "null";
            }
            return objectMapper.writerWithDefaultPrettyPrinter().writeValueAsString(result);
        } catch (Exception e) {
            return String.valueOf(result);
        }
    }

    protected void logEntry(String methodName, String className, String parameters) {
        logger.info(entryMessage, annotationType, className, methodName, parameters);
    }

    protected void logExit(String methodName, String className, String result) {
        logger.info(exitMessage, annotationType, className, methodName, result);
    }

    protected void logError(String methodName, String className, Exception e) {
        logger.error(errorMessage, annotationType, className, methodName, e.getMessage());
    }
}