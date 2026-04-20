package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation "développement" : retourne 150.0
 * Active uniquement avec le profil Spring "dev".
 *   ctx.getEnvironment().setActiveProfiles("dev") => calcul() = 300.0
 *
 * Variante A (@Primary) : décommenter @Primary pour en faire
 * le bean par défaut quand aucun profil n'est actif.
 */
// @Primary
@Component("dao2")
@Profile("dev")
public class DaoImpl2 implements IDao {
    @Override
    public double getValue() { return 150.0; }
}
