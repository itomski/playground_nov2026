package de.lubowiecki.zeit;

import java.time.LocalDate;
import java.time.Period;

public class PeriodTest {

    public static void main(String[] args) {

        // LocalDate, LocalTime, LocalDateTime sind IMMUTABLE

        Period abstand = Period.of(1,0,20);
        System.out.println(abstand);

        LocalDate heute = LocalDate.now();
        System.out.println(heute);
        LocalDate zukunft = heute.plus(abstand);
        System.out.println(zukunft);
        LocalDate vergangenheit = heute.minus(abstand);
        System.out.println(vergangenheit);

        abstand = heute.until(vergangenheit);
        System.out.println(abstand);
    }
}
