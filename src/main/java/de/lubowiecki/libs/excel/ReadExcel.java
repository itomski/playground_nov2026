package de.lubowiecki.libs.excel;

import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;

import java.io.FileInputStream;
import java.util.Iterator;

public class ReadExcel {

    public static void main(String[] args) {

        final String FILE_NAME = "kundenliste_shield.xlsx";

        try(FileInputStream in = new FileInputStream(FILE_NAME);
            Workbook workbook = new HSSFWorkbook(in)) {

            Sheet sheet = workbook.getSheet("Kunden");

            Iterator<Row> rows = sheet.rowIterator();

            while(rows.hasNext()) {
                Row row = rows.next(); // Zeile auswählen

                Iterator<Cell> cells = row.cellIterator();
                while(cells.hasNext()) {
                    Cell cell = cells.next(); // Zelle auswählen
//                    System.out.print(cell.getStringCellValue()); // Zelle ausgeben
//                    System.out.print(";");

                    switch(cell.getCellType()) { // Mit Typunterscheidung
                        case STRING -> System.out.print(cell.getStringCellValue());
                        case NUMERIC -> System.out.print(cell.getNumericCellValue());
                        case BOOLEAN -> System.out.print(cell.getBooleanCellValue());
                    }
                    System.out.print("; ");
                }
                System.out.println();
            }
        }
        catch (Exception e) {
            System.out.println("Problem beim Lesen");
        }


    }
}
