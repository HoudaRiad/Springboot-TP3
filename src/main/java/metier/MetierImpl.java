package metier;

import dao.IDao;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import javax.annotation.PostConstruct;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║   CLASSE METIER — NE PAS MODIFIER (OCP/DIP)     ║
 * ╚══════════════════════════════════════════════════╝
 *
 * MetierImpl ne contient aucun @Qualifier.
 * C'est la configuration externe (profil, @Primary, alias @Bean,
 * ou propriété) qui détermine quelle implémentation IDao est injectée.
 *
 * Principe OCP : on étend le comportement (nouvelle implémentation IDao)
 * sans modifier cette classe.
 * Principe DIP : MetierImpl dépend de l'abstraction IDao, pas d'une
 * implémentation concrète.
 */
@Component("metier")
public class MetierImpl implements IMetier {

    @Autowired
    private IDao dao;   // injection par type — pas de @Qualifier ici

    /**
     * Trace non intrusive au démarrage : permet de vérifier
     * quelle implémentation a été injectée sans modifier la logique.
     */
    @PostConstruct
    private void init() {
        System.out.println("[TRACE] DAO injecté = " + dao.getClass().getSimpleName());
    }

    @Override
    public double calcul() {
        return dao.getValue() * 2;
    }
}
