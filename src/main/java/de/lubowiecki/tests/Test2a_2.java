package de.lubowiecki.tests;

public class Test2a_2 {

    static int x = 10;
    int x2 = 20;
    int x3 = 100;

    public static void main(String[] args) {

        new Test2a_2().machWas();


        int[] i = {10,12,13};

        for(int x = 0; x < i.length; System.out.println(i[x] + " "))
            x++;

        // 1. wird einmalig beim Start der Schleife ausgeführt
        // 2. Prüfung wird beim jeden durchlauf ausgeführt
        // 3. Body wird jedes mal ausgeführt - wenn true
        // 4. Letzter Teil der for-Schleife
        for(int x = 0; x < i.length; x++)
            System.out.println(i[x] + " ");

    }

    public void machWas() {

        int x = 30;
        int x2 = 50;
        System.out.println(x); // lokale Variable
        System.out.println(Test2a_2.x); // Klassen-Variable
        System.out.println(x2); // lokale Variable
        System.out.println(this.x2); // Instanz-Variable
        System.out.println(x3); // Instanz-Variable - direkter Zugriff möglich
    }
}
