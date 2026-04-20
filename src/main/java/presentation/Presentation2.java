package presentation;

import metier.IMetier;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

/**
 * ╔══════════════════════════════════════════════════╗
 * ║   POINT D'ENTRÉE — NE PAS MODIFIER (OCP)        ║
 * ╚══════════════════════════════════════════════════╝
 *
 * Pour basculer d'implémentation, décommenter UNE SEULE action ci-dessous.
 *
 * ┌─────────────────────────────────────────────────────────────────┐
 * │  MÉCANISME 1 — Profils Spring                                   │
 * │  Décommenter une ligne setActiveProfiles() :                    │
 * │    "prod"  => DaoImpl        (100.0) => calcul() = 200.0       │
 * │    "dev"   => DaoImpl2       (150.0) => calcul() = 300.0       │
 * │    "file"  => DaoFile        (180.0) => calcul() = 360.0       │
 * │    "api"   => DaoApi         (220.0) => calcul() = 440.0       │
 * ├─────────────────────────────────────────────────────────────────┤
 * │  MÉCANISME 2 — Propriété externe (Variante C)                   │
 * │  Laisser les profils commentés.                                 │
 * │  Éditer src/main/resources/app.properties :                     │
 * │    dao.target=daoApi  => DaoApiDefault   (220.0) => 440.0      │
 * ├─────────────────────────────────────────────────────────────────┤
 * │  MÉCANISME 3 — @Primary (Variante A)                            │
 * │  Laisser les profils commentés.                                 │
 * │  Décommenter @Primary sur l'une des classes DaoXxxDefault.     │
 * ├─────────────────────────────────────────────────────────────────┤
 * │  MÉCANISME 4 — Alias @Bean (Variante B)                         │
 * │  Laisser les profils commentés.                                 │
 * │  Décommenter @Configuration dans DaoAliasConfig et choisir     │
 * │  la cible voulue (DaoApi, DaoFile, DaoImpl2...).               │
 * └─────────────────────────────────────────────────────────────────┘
 */
@Configuration
@ComponentScan(basePackages = {"dao", "metier", "config"})
public class Presentation2 {

    public static void main(String[] args) {

        AnnotationConfigApplicationContext ctx =
                new AnnotationConfigApplicationContext();

        // ── Mécanisme 1 : activer UN profil (décommenter une seule ligne) ──
        // ctx.getEnvironment().setActiveProfiles("prod");   // => 200.0
        // ctx.getEnvironment().setActiveProfiles("dev");    // => 300.0
        ctx.getEnvironment().setActiveProfiles("file");   // => 360.0
        // ctx.getEnvironment().setActiveProfiles("api");    // => 440.0
        // ──────────────────────────────────────────────────────────────────

        ctx.register(Presentation2.class);
        ctx.refresh();

        IMetier metier = ctx.getBean(IMetier.class);
        System.out.println("Résultat = " + metier.calcul());

        ctx.close();
    }
}
