package de.lubowiecki.lambdas;

import de.lubowiecki.Person;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class ComparatorTest {

    static void main() {

        List<Person> personen = new ArrayList<>();
        personen.add(new Person("Peter", "Parker"));
        personen.add(new Person("Tony", "Stark"));
        personen.add(new Person("Bruce", "Banner"));
        personen.add(new Person("Carol", "Danvers"));
        personen.add(new Person("Scott", "Lang"));
        personen.add(new Person("Scott", "Danvers"));

        // Natürliche Ordnung
        Collections.sort(personen);

        // Vergleichsobjekt
        // int compare(T o1, T o2);
        Comparator<Person> nachVorname = (p1, p2) -> p1.getVorname().compareTo(p2.getVorname());
        Comparator<Person> nachNachname = (p1, p2) -> p1.getNachname().compareTo(p2.getNachname());

        // zweiter Parameter ist der Comparator
        //Collections.sort(personen, nachVorname);
        //Collections.sort(personen, nachNachname);
        // Comparatoren verbinden
        Collections.sort(personen, nachVorname.thenComparing(nachNachname));

        System.out.println(personen);
    }
}
