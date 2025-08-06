package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.repository.enabled", havingValue = "true")
public class RepositoryLoggingAspect extends AbstractLoggingAspect {

    public RepositoryLoggingAspect() {
        super("Repository",
              "🗄️ [{}] Début de l'accès aux données: {}#{} - Paramètres: {}",
              "💾 [{}] Fin de l'accès aux données: {}#{} - Résultat: {}",
              "🚫 [{}] Erreur d'accès aux données: {}#{} - Erreur: {}");
        logger.info("RepositoryLoggingAspect chargé");
    }

    @Around("within(@org.springframework.stereotype.Repository *)")
    public Object logRepository(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
