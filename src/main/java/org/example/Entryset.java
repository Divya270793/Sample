package org.example;

// Java program demonstrating use of entrySet()

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.stream.Stream;

class Entryset {
    public static void main(String[] args)
    {
        // making map of Integer keys and String values
        Map<Integer, String> map = new HashMap<>();

        // adding the key-value pairs to map
        map.put(1, "Geeks");
        map.put(2, "For");
        map.put(3, "Geeks");

        map.put(null, "endu");
        map.put(null, "Ardhendu");
        map.put(4, null);
        map.put(6, null);


        // below are the different and simple ways out of
        // many to iterate over the entrySet()

        // iterating the key value pair using for each loop
        for (Map.Entry<Integer, String> entry :map.entrySet())
        {
            //Integer key = (Integer)entry.getKey();
          //  String value = entry.getValue();

         //   System.out.println(key + "==" + value);
            System.out.println(entry);
        }

        // iterating the key-value pairs using iterator
        Iterator<Map.Entry<Integer, String>> itr = map.entrySet().iterator();

        while (itr.hasNext()) {
            System.out.println(itr.next());
        }

        // iterating the key-value pairs using Stream.of()
        // method
        Stream.of(map.entrySet().toArray())
                .forEach(System.out::println);
    }
}


