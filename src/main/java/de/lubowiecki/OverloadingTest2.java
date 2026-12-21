package de.lubowiecki;

public class OverloadingTest2 {

    public static void main(String[] args) {

        byte b1 = 10;
        Byte b2 = 10;
        Integer i1 = 10;
        doSomething(10); // int
        doSomething(b1); // byte
        doSomething(b2); // byte: Unboxing
        doSomething(i1); // Integer
        doSomething(10,15,22,-8); // int-VarArg
        doSomething(); // int-VarArg
    }

    public static void doSomething(byte v) {
        System.out.println("byte");
    }

    public static void doSomething(int v) {
        System.out.println("int");
    }

    public static void doSomething(Integer v) {
        System.out.println("Integer");
    }

    public static void doSomething(byte... v) {
        System.out.println("byte-VarArg");
    }

    public static void doSomething(int... v) {
        System.out.println("int-VarArg");
    }
}
