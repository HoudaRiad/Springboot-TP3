package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation "API externe" : retourne 220.0
 * Active uniquement avec le profil Spring "api".
 *   ctx.getEnvironment().setActiveProfiles("api") => calcul() = 440.0
 */
@Component("daoApi")
@Profile("api")
public class DaoApi implements IDao {
    @Override
    public double getValue() { return 220.0; }
}
