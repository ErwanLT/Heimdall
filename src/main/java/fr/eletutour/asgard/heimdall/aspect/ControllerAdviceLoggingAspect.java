package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.controlleradvice.enabled", havingValue = "true")
public class ControllerAdviceLoggingAspect extends AbstractLoggingAspect {

    public ControllerAdviceLoggingAspect() {
        super("ControllerAdvice",
              "⚠️ [{}] Début du traitement d'exception: {}#{} - Paramètres: {}",
              "✅ [{}] Fin du traitement d'exception: {}#{} - Résultat: {}",
              "💥 [{}] Erreur dans le traitement d'exception: {}#{} - Erreur: {}");
        logger.info("ControllerAdviceLoggingAspect chargé");
    }

    @Around("@within(org.springframework.web.bind.annotation.ControllerAdvice)")
    public Object logControllerAdvice(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
