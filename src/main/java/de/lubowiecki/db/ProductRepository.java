package de.lubowiecki.db;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class ProductRepository {

    private static final String URL = "jdbc:sqlite:daten.db";
    private static final String TABLE = "produkte";

    public ProductRepository() throws SQLException {
        createTable();
    }

    public boolean insert(Produkt p) throws SQLException {
        try(Connection verbindung = DriverManager.getConnection(URL);
            Statement stmt = verbindung.createStatement()) {

            // TODO: Gegen SQL-Injection absichern
            final String SQL_TPL = "INSERT INTO " + TABLE + " (name, beschreibung, preis) VALUES('%s', '%s', '%f')";
            stmt.execute(String.format(SQL_TPL, p.getName(), p.getBeschreibung(), p.getPreis()));

            if(stmt.getUpdateCount() > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean update(Produkt p) throws SQLException {

        try(Connection verbindung = DriverManager.getConnection(URL);
            Statement stmt = verbindung.createStatement()) {

            // TODO: Gegen SQL-Injection absichern
            final String SQL_TPL = "UPDATE " + TABLE + " SET name = '%s', beschreibung = '%s', preis = '%f' WHERE id = " + p.getId();
            stmt.execute(String.format(SQL_TPL, p.getName(), p.getBeschreibung(), p.getPreis()));

            if(stmt.getUpdateCount() > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean delete(Produkt p) throws SQLException {
        return deleteById(p.getId());
    }

    public boolean deleteById(int id) throws SQLException {

        try(Connection verbindung = DriverManager.getConnection(URL);
            Statement stmt = verbindung.createStatement()) {

            final String SQL = "DELETE FROM " + TABLE + " WHERE id = " + id;
            stmt.execute(SQL);

            if(stmt.getUpdateCount() > 0) {
                return true;
            }
        }
        return false;
    }

    public List<Produkt> find() throws SQLException {

        try(Connection verbindung = DriverManager.getConnection(URL); // liefert eine DB-Verbindung
            Statement stmt = verbindung.createStatement()) {

            final String SQL = "SELECT * FROM " + TABLE;
            stmt.execute(SQL); // Befehl auf der Datenbank ausführen
            ResultSet results = stmt.getResultSet(); // Passende Datensätze holen

            List<Produkt> produkte = new ArrayList<>();

            while(results.next()) {
                Produkt p = new Produkt();
                p.setId(results.getInt("id"));
                p.setName(results.getString("name"));
                p.setBeschreibung(results.getString("beschreibung"));
                p.setPreis(results.getDouble("preis"));
                produkte.add(p);
            }
            return produkte;
        }
    }

    public Optional<Produkt> find(int id) throws SQLException {

        try(Connection verbindung = DriverManager.getConnection(URL); // liefert eine DB-Verbindung
            Statement stmt = verbindung.createStatement()) {

            final String SQL = "SELECT * FROM " + TABLE + " WHERE id = " + id;
            stmt.execute(SQL); // Befehl auf der Datenbank ausführen
            ResultSet results = stmt.getResultSet(); // Passende Datensätze holen

            if(results.next()) {
                Produkt p = new Produkt();
                p.setId(results.getInt("id"));
                p.setName(results.getString("name"));
                p.setBeschreibung(results.getString("beschreibung"));
                p.setPreis(results.getDouble("preis"));
                return Optional.of(p);
            }
            return Optional.empty();
        }
    }

    private boolean createTable() throws SQLException {

        final String SQL = "CREATE TABLE IF NOT EXISTS " + TABLE + " (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "name TEXT NOT NULL, " +
                "beschreibung TEXT, " +
                "preis REAL NOT NULL)";

        try(Connection verbindung = DriverManager.getConnection(URL); // liefert eine DB-Verbindung
            Statement stmt = verbindung.createStatement()) {
             return stmt.execute(SQL);
        }
    }
}
