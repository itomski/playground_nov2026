package de.lubowiecki.libs.excel;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

public class WriteExcel {

    public static void main(String[] args) {

        List<Kunde> kunden = new ArrayList<>();
        kunden.add(new Kunde("Peter", "Parker", "p.parker@shield.org"));
        kunden.add(new Kunde("Bruce", "Banner", "b.banner@shield.org"));
        kunden.add(new Kunde("Carol", "Danvers", "c.danvers@shield.org"));
        kunden.add(new Kunde("Tony", "Stark", "t.stark@shield.org"));
        kunden.add(new Kunde("Natasha", "Romanov", "n.romanov@shield.org"));

        final String FILE_NAME = "kundenliste_shield.xlsx";

        try(Workbook workbook = new HSSFWorkbook();
            FileOutputStream out = new FileOutputStream(FILE_NAME)) {

            Sheet sheet = workbook.createSheet("Kunden"); // Datenblatt erzeugen

            int rowIdx = 0;
            // Datenblatt mit Daten füllen
            for(Kunde kunde : kunden) {
                Row row = sheet.createRow(rowIdx++); // Zeile pro Datensatz anlegen

                int cellIdx = 0;
                Cell cell = row.createCell(cellIdx++); // Zelle erzeugen
                cell.setCellValue(kunde.getVorname()); // Zelle füllen
                cell = row.createCell(cellIdx++);
                cell.setCellValue(kunde.getNachname());
                cell = row.createCell(cellIdx++);
                cell.setCellValue(kunde.getEmail());
            }

            workbook.write(out); // Datei Speichern
        }
        catch (Exception e) {
            System.out.println("Problem beim Speichern.");
        }
    }
}
