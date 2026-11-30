package de.lubowiecki.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 *
 * @param <T> Entity-Typ
 * @param <U> Typ der ID
 */
abstract public class AbstractRepository<T, U> {

    private final String TABLE;

    public AbstractRepository(String table) {
        this.TABLE = table;
    }

    public abstract boolean insert(T o) throws SQLException;

    public abstract boolean update(T o) throws SQLException;

    public abstract boolean delete(T o) throws SQLException;

    public boolean deleteById(U id) throws SQLException {

        final String SQL = "DELETE FROM " + TABLE + " WHERE id = " + id;

        try(Connection verbindung = DbUtils.getConnection();
            Statement stmt = verbindung.createStatement()) {

            stmt.execute(SQL);

            if(stmt.getUpdateCount() > 0) {
                return true;
            }
        }
        return false;
    }

    public List<T> find() throws SQLException {

        final String SQL = "SELECT * FROM " + TABLE;

        try(Connection verbindung = DbUtils.getConnection();
            Statement stmt = verbindung.createStatement()) {

            stmt.execute(SQL);
            ResultSet results = stmt.getResultSet();

            List<T> liste = new ArrayList<>();

            while(results.next()) {
                liste.add(populate(results));
            }
            return liste;
        }
    }

    public abstract Optional<T> find(U id) throws SQLException;

    protected abstract T populate(ResultSet results) throws SQLException;

    protected abstract boolean createTable() throws SQLException;
}
