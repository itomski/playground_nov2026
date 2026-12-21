package de.lubowiecki.tests;

public class TestFinal_1 {

    public static void main(String[] args) {

//        String s = "ABCDEF";
//        System.out.println(s.charAt(s.length())); // StringIndexOutOfBoundsException

        byte in = 100;

        switch(in) {

            case 100:
                System.out.println("A");
                break;

//            case 150:
//                System.out.println("B");
//                break;
        }

        System.out.println();

        BA ba1 = new BB();

        System.out.println();

        BB ba2 = new BB();

        System.out.println(ba1 instanceof Object); // IS-A Object
        System.out.println(ba1 instanceof BB); // IS-A BB
        System.out.println(ba1 instanceof BA); // IS-A BA
    }
}

class BA {

    public BA() {
        System.out.println("C: BA");
    }

    {
        System.out.println("I: BA");
    }

    static {
        System.out.println("SI: BA");
    }
}

class BB extends BA {

    public BB() {
        //super();
        System.out.println("C: BB");
    }

    {
        System.out.println("I: BB");
    }

    static {
        System.out.println("SI: BB");
    }
}

