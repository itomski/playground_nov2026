package de.lubowiecki.db;

import java.sql.*;

public class Basics {

    private static final String URL = "jdbc:sqlite:daten.db";
    private static final String TBL_ROW_TPL = "| %6s | %20s | %25s| %10.2f |\n";

    static void main() {

        Produkt p1 = new Produkt("Socken", "Blau, weich, 100% Wolle", 8.99);
        try {
            if(insertToDB(p1))
                System.out.println("Gespeichert!");
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
        }
        readFromDB();

    }

    private static boolean insertToDB(Produkt produkt) throws SQLException {
        // try-with-resources kann auch ohne catch/finally arbeiten
        try(Connection verbindung = DriverManager.getConnection(URL);
            Statement stmt = verbindung.createStatement()) {

            final String SQL_TPL = "INSERT INTO produkte (name, beschreibung, preis) VALUES('%s', '%s', '%f')";
            stmt.execute(String.format(SQL_TPL, produkt.getName(), produkt.getBeschreibung(), produkt.getPreis()));

            if(stmt.getUpdateCount() > 0) { // Anzahl durchgeführter Änderungen
                return true;
            }
        }
        return false;
    }

    private static void readFromDB() {
        // try-with-resources
        try(Connection verbindung = DriverManager.getConnection(URL); // liefert eine DB-Verbindung
                Statement stmt = verbindung.createStatement()) {

            // * = Alle Spalten
            // produkte = Tabelle
            // final String SQL = "SELECT * FROM produkte WHERE preis > 12.0";
            final String SQL = "SELECT * FROM produkte";
            stmt.execute(SQL); // Befehl auf der Datenbank ausführen
            ResultSet results = stmt.getResultSet(); // Passende Datensätze holen

            while(results.next()) {
                System.out.printf(
                        TBL_ROW_TPL,
                        results.getInt("id"),
                        results.getString("name"),
                        results.getString("beschreibung"),
                        results.getDouble("preis")
                );
            }

            // Offene Ressource wird am Ende des Blocks automatisch geschlossen
        }
        catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
