package de.lubowiecki.tests;

import java.io.FileOutputStream;
import java.io.IOException;

public class Test1 {

    public static void main(String... args) { // String-VarArgs bei main-Methode auch möglich

        try {
            //...
        }
        catch(RuntimeException e) { // RuntimeExceptions: Können IMMER gefangen werden
            System.out.println(e.getMessage());
        }

        try {
            //...
        }
        catch(Exception e) { // Exceptions: Kann IMMER gefangen werden - obwohl Checked
            System.out.println(e.getMessage());
        }

        try {
            new FileOutputStream("..."); // Kann eine IOException verursachen
        }
        // Andere CheckedExceptions können nur gefangen werden, wenn sie auftauchen KÖNNEN
        catch(IOException e) {
            System.out.println(e.getMessage());
        }

        { // Subblock innerhalb einer Methode
            // Scope ist kleiner als der von der Methode
        }
    }
}
