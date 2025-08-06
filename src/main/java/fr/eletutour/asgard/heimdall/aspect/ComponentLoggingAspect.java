package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.component.enabled", havingValue = "true")
public class ComponentLoggingAspect extends AbstractLoggingAspect {

    public ComponentLoggingAspect() {
        super("Component",
              "🔨 [{}] Début de l'exécution: {}#{} - Paramètres: {}",
              "✨ [{}] Fin de l'exécution: {}#{} - Résultat: {}",
              "💢 [{}] Erreur d'exécution: {}#{} - Erreur: {}");
        logger.info("ComponentLoggingAspect chargé");
    }

    @Around("within(@org.springframework.stereotype.Component *)")
    public Object logComponent(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
