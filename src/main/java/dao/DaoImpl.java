package dao;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

/**
 * Implémentation "production" : retourne 100.0
 * Active uniquement avec le profil Spring "prod".
 *   ctx.getEnvironment().setActiveProfiles("prod") => calcul() = 200.0
 */
@Component("dao")
@Profile("prod")
public class DaoImpl implements IDao {
    @Override
    public double getValue() { return 100.0; }
}
