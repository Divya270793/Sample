package org.example;
import java.util.*;
import java.util.TreeMap;

class TreeMap2 {

    // Main driver method
    public static void main(String[] args)
    {

        // Creating an empty TreeMap by
        // declaring object of integer, strings pairs
        TreeMap<Integer, String> treemap
                = new TreeMap<Integer, String>();

        // Populating values in the TreeMap
        // using put() method
        treemap.put(2, "two");
        treemap.put(1, "one");
        treemap.put(3, "three");
        treemap.put(6, "six");
        treemap.put(5, "five");
        treemap.put(9, "nine");

        // Printing the lowest entry in TreeMap by
        // using firstKey() method
        System.out.println("Lowest key is: "
                + treemap.tailMap(2,false));
        System.out.println("Lowest key is: "
                + treemap.subMap(3,false,6,false));
        System.out.println(treemap);
    }
}