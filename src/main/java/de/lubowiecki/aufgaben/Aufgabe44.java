package de.lubowiecki.aufgaben;

public class Aufgabe44 {

    /*
    Schreibe eine Klasse zum Verschlüsseln von Nachrichten. Entwerfe dazu ein Interface
    CryptoUnit mit folgenden zwei Methoden.

    String encode(String str)
    String decode(String str)

    Implementiere danach das Interface 2 mal d.h. baue zwei Klassen die diese zwei Methoden
    unterschiedlich einbauen.

    Erste Implementierung verschiebt jeden Buchstaben des Textes um zwei Buchstaben weiter
    im Alphabet. Die andere Implementierung verschiebt es um zwei Buchstaben zurück im Alphabet.

    Teste beide Klassen indem du jeweils einen Text kodierst und danach wieder dekodierst.

    Info: https://studyflix.de/informatik/caesar-verschlusselung-1606
     */

    public static void main(String[] args) {

        String text = "ABC";
        String[] sammlung = text.split("");
        StringBuilder erg = new StringBuilder();
        int verschiebung = 3;
        for(String zeichen : sammlung) {
            int zeichenCode = zeichen.charAt(0) + verschiebung;
            erg.append((char)zeichenCode);
        }
        System.out.println(erg);
    }
}
