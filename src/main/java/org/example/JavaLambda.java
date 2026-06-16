package org.example;

interface Interface1 {

    public void add ( int a , int b);
}

public class JavaLambda {

    public static void main(String[] args) {
        Interface1 i = (a,b)-> System.out.println("Sum is " + (a + b));
        i.add (1,2);
        i.add (300,400);
    }

}
