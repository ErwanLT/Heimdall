package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.service.enabled", havingValue = "true")
public class ServiceLoggingAspect extends AbstractLoggingAspect {

    public ServiceLoggingAspect() {
        super("Service",
              "⚙️ [{}] Début du traitement métier: {}#{} - Paramètres: {}",
              "🔧 [{}] Fin du traitement métier: {}#{} - Résultat: {}",
              "💥 [{}] Erreur métier: {}#{} - Erreur: {}");
        logger.info("ServiceLoggingAspect chargé");
    }

    @Around("within(@org.springframework.stereotype.Service *)")
    public Object logService(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
