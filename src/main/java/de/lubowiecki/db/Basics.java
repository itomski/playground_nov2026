package de.lubowiecki.db;

import java.sql.*;

public class Basics {

    private static final String URL = "jdbc:sqlite:daten.db";
    private static final String TBL_ROW_TPL = "| %6s | %20s | %25s| %10.2f |\n";

    static void main() {

        // writeToDB();
        readFromDB();

    }

    private static void writeToDB() {
        try(Connection verbindung = DriverManager.getConnection(URL);
            Statement stmt = verbindung.createStatement()) {

            final String SQL = "INSERT INTO produkte (name, beschreibung, preis) VALUES('Spaten', 'Ganz tolles Ding', 25.99)";
            stmt.execute(SQL);

            if(stmt.getUpdateCount() > 0) { // Anzahl durchgeführter Änderungen
                System.out.println("gespeichert");
            }
        }
        catch(SQLException e) {
            System.out.println(e.getMessage());
        }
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

//                System.out.println(results.getInt("id")); // Daten einer Spalte ausgeben
//                System.out.println(results.getString("name"));
//                System.out.println(results.getString("beschreibung"));
//                System.out.println(results.getDouble("preis"));
//                System.out.println();
            }

            // Offene Ressource wird am Ende des Blocks automatisch geschlossen
        }
        catch(SQLException e) {
            System.out.println(e.getMessage());
        }
    }
}
