package config;

import dao.IDao;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.DependsOn;
import org.springframework.context.annotation.Profile;
import org.springframework.context.annotation.PropertySource;
import org.springframework.context.support.PropertySourcesPlaceholderConfigurer;

import java.util.Map;

/**
 * Variante C — Sélection de l'implémentation IDao par propriété externe
 * ────────────────────────────────────────────────────────────────────────
 * Lit dao.target dans app.properties et crée dynamiquement le bean "dao"
 * correspondant, sans modifier MetierImpl ni Presentation2.
 *
 * ACTIVATION :
 *   1. Laisser les profils inactifs dans Presentation2
 *   2. S'assurer que DaoAliasConfig est désactivé (@Configuration commenté)
 *   3. Éditer src/main/resources/app.properties :
 *        dao.target=dao      => DaoImplDefault  (100.0) => 200.0
 *        dao.target=dao2     => DaoImpl2Default (150.0) => 300.0
 *        dao.target=daoFile  => DaoFileDefault  (180.0) => 360.0
 *        dao.target=daoApi   => DaoApiDefault   (220.0) => 440.0
 *
 * FONCTIONNEMENT :
 *   Spring injecte automatiquement tous les beans IDao dans une Map<String,IDao>
 *   où la clé est le nom du bean (@Component("dao2"), etc.).
 *   selectedDao() choisit la bonne entrée selon la valeur de dao.target.
 */
@Configuration
@PropertySource("classpath:app.properties")
@Profile("!prod & !dev & !file & !api")
public class PropertyDrivenConfig {

    /**
     * Map de tous les beans IDao disponibles, indexés par leur nom de bean.
     * Exemple (sans profil actif) :
     *   { "dao" -> DaoImplDefault, "dao2" -> DaoImpl2Default,
     *     "daoFile" -> DaoFileDefault, "daoApi" -> DaoApiDefault }
     */
    private final Map<String, IDao> candidates;

    public PropertyDrivenConfig(Map<String, IDao> candidates) {
        this.candidates = candidates;
    }

    /**
     * Valeur lue depuis app.properties.
     * Valeur par défaut "dao" si la propriété est absente.
     */
    @Value("${dao.target:dao}")
    private String target;

    /**
     * Crée le bean nommé "dao" en sélectionnant l'implémentation
     * correspondant à dao.target dans la map des candidats.
     *
     * @DependsOn garantit que propertySourcesPlaceholderConfigurer
     * est initialisé avant que @Value soit résolu.
     */
    @Bean(name = "dao")
    @DependsOn("propertySourcesPlaceholderConfigurer")
    public IDao selectedDao() {
        System.out.println("[PROPERTY] dao.target lu = '" + target + "'");
        IDao bean = candidates.get(target);
        if (bean == null) {
            throw new IllegalArgumentException(
                "Implémentation inconnue : '" + target + "'" +
                "\nValeurs possibles : dao | dao2 | daoFile | daoApi"
            );
        }
        System.out.println("[PROPERTY] Implémentation choisie -> " + bean.getClass().getSimpleName());
        return bean;
    }

    /**
     * Nécessaire en dehors de Spring Boot pour activer la résolution
     * des placeholders ${...} dans les annotations @Value.
     * Doit être static pour être traité tôt dans le cycle de vie du contexte.
     */
    @Bean
    public static PropertySourcesPlaceholderConfigurer propertySourcesPlaceholderConfigurer() {
        return new PropertySourcesPlaceholderConfigurer();
    }
}
