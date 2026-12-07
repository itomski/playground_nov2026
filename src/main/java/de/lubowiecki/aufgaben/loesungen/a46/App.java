package de.lubowiecki.aufgaben.loesungen.a46;

import java.util.Arrays;

public class App {

    public static void main(String[] args) {

        String[] erg = ChunkUtil.chunk("ABC", 3);
        System.out.println(Arrays.toString(erg));

        String part = ChunkUtil.firstChunk("ABCDEFGHIJ", 3);
        System.out.println(part);

        part = ChunkUtil.lastChunk("ABCDEFGHIJ", 3);
        System.out.println(part);
    }
}
