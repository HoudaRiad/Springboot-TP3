package config;

import dao.DaoApi;

import dao.DaoFile;
import dao.IDao;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Profile;

/**
 * Variante B — Alias de bean via @Bean de configuration
 * ──────────────────────────────────────────────────────
 * Crée un bean nommé "dao" qui délègue à l'implémentation de votre choix.
 * MetierImpl reçoit ce bean sans savoir à quelle classe concrète il correspond.
 *
 * ACTIVATION :
 *   1. Décommenter @Configuration ci-dessous
 *   2. S'assurer qu'aucun profil Spring n'est actif dans Presentation2
 *   3. S'assurer que PropertyDrivenConfig est désactivé (son @Configuration commenté)
 *
 * CHANGEMENT DE CIBLE :
 *   Modifier uniquement le type du paramètre de daoAlias() :
 *     DaoImpl2Default target  => 300.0
 *     DaoFile target         => 360.0   (utiliser DaoFileDefault si sans profil)
 *     DaoApi target          => 440.0   (utiliser DaoApiDefault si sans profil)
 */
// @Configuration   // <- décommenter pour activer cette variante
@Profile("!prod & !dev & !file & !api")
public class DaoAliasConfig {

    /**
     * Bean "dao" aliasé sur DaoApiDefault (220.0 => calcul() = 440.0).
     *
     * Pour changer la cible, remplacer le type du paramètre :
     *   DaoImplDefault   => 200.0
     *   DaoImpl2Default  => 300.0
     *   DaoFileDefault   => 360.0
     *   DaoApiDefault    => 440.0
     */
    }
