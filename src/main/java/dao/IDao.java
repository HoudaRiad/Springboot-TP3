package dao;

/**
 * Interface DAO — contrat d'accès aux données.
 * MetierImpl dépend uniquement de cette abstraction (DIP).
 */
public interface IDao {
    double getValue();
}
