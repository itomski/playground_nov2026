package de.lubowiecki.db;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;

public class KundeRepository extends AbstractRepository<Kunde, Long> {

    public KundeRepository() {
        super("kunden"); // Tabellenname
    }

    @Override
    public boolean insert(Kunde o) throws SQLException {
        return false;
    }

    @Override
    public boolean update(Kunde o) throws SQLException {
        return false;
    }

    @Override
    public boolean delete(Kunde o) throws SQLException {
        return false;
    }

    @Override
    public Optional<Kunde> find(Long id) throws SQLException {
        return Optional.empty();
    }

    @Override
    protected Kunde populate(ResultSet results) throws SQLException {
        return null;
    }

    @Override
    protected boolean createTable() throws SQLException {
        return false;
    }
}
