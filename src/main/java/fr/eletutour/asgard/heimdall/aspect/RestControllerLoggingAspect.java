package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.rest.enabled", havingValue = "true")
public class RestControllerLoggingAspect extends AbstractLoggingAspect {

    public RestControllerLoggingAspect() {
        super("RestController",
              "🚀 [{}] Début de l'appel API: {}#{} - Paramètres: {}",
              "✅ [{}] Fin de l'appel API: {}#{} - Résultat: {}",
              "❌ [{}] Erreur API: {}#{} - Erreur: {}");
        logger.info("RestControllerLoggingAspect chargé");
    }

    @Around("within(@org.springframework.web.bind.annotation.RestController *)")
    public Object logRestController(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
