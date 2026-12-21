package de.lubowiecki.patterns.decorator;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class App {

    public static void main(String[] args) {

//        try(BufferedWriter out = new BufferedWriter(new FileWriter("content.txt"))) {
//            // schreiben
//        }
//        catch (IOException e) {
//            System.out.println("Problem");
//        }

        //Hero hero = new FlyDecorator(new StrengthDecorator(new BasicHero()));
        Hero hero = new StrengthDecorator(new FlyDecorator(new BasicHero()));
        hero.useSpecialForce();

    }
}
