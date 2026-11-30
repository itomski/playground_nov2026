package de.lubowiecki.db;

import java.sql.SQLException;
import java.util.Optional;

public class CrudTest {

    // Create
    // Read
    // Update
    // Delete

    static void main() {

        // ORM Pattern: Objekt-Relationals-Mapping
        // DataMapper - Daten-Klasse + Mapper-Klasse
        // ActiveRecord - Datenklasse enthält DB-Logik


        try {
            // Mapper-Klasse
            ProductRepository repo = new ProductRepository();

            // Daten-Klasse

            // INSERT
//            Produkt p = new Produkt("Hammer", "Aus Stahl", 25.99);
//            if (repo.insert(p))
//                System.out.println("Gespeichert");

            // DELETE
//            if(repo.deleteById(2))
//                System.out.println("Gelöscht!");

            // READ
            for(Produkt p : repo.find()) {
                System.out.println(p);
            }

            // READ
//            repo.find(15).ifPresent(p -> System.out.println(p));

            // UPDATE
//            Optional<Produkt> op = repo.find(6);
//            if(op.isPresent()) {
//                Produkt p = op.get();
//                p.setBeschreibung("Gelb, kratzig, Plastik");
//                p.setPreis(2.99);
//                if(repo.update(p)) {
//                    System.out.println("Geändert!");
//                }
//            }
        }
        catch (SQLException e) {
            System.out.println(e.getMessage());
            System.out.println("Problem beim speichern");
        }
    }
}
