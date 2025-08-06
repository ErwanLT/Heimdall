package fr.eletutour.asgard.heimdall.aspect;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.stereotype.Component;

@Aspect
@Component
@ConditionalOnProperty(name = "heimdall.logging.controller.enabled", havingValue = "true")
public class ControllerLoggingAspect extends AbstractLoggingAspect {

    public ControllerLoggingAspect() {
        super("Controller",
              "📝 [{}] Début du rendu de vue: {}#{} - Paramètres: {}",
              "📄 [{}] Fin du rendu de vue: {}#{} - Résultat: {}",
              "⚠️ [{}] Erreur de rendu: {}#{} - Erreur: {}");
        logger.info("ControllerLoggingAspect chargé");
    }

    @Around("within(@org.springframework.stereotype.Controller *)")
    public Object logController(ProceedingJoinPoint joinPoint) throws Throwable {
        return logMethod(joinPoint);
    }
}
