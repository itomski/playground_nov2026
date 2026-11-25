package de.lubowiecki;

public class InterfaceVererbung {

    public static void main(String[] args) {

    }
}

class Aa extends Ba implements Ia, Ib {

    @Override
    public void method5() { // Muss implementiert werden, da die Vererbung einen Konflikt verursacht
        Ia.super.method5();
    }
}

class Ba {

    void method1() {
        //...
    }
}

class Bb {

    void method2() {
        //...
    }
}

interface Ia {

    default void method3() {
        //...
    }

    default void method5() {
        //...
    }
}

interface Ib {

    default void method4() {
        //...
    }

    default void method5() {
        //...
    }
}