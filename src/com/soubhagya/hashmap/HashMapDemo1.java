package com.soubhagya.hashmap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class HashMapDemo1 {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("one", 1);
        map.put("two", 2);
        map.put("three", 3);
        map.put("four", 4);
        map.put("five", 5);
        map.put("six", 6);
        map.put("seven", 7);
        System.out.println(map);

        /*
        Iterate Map in multiple approaches
         */
        //Approach 1
        //using for loop(not recommanded)
        List<String> listOfKeys = new ArrayList<>(map.keySet());
        for (int i = 0; i < listOfKeys.size(); i++) {
            String key = listOfKeys.get(i);
            System.out.println(key + "-" + map.get(key));
        }
        //Approach 2
        //by using keySet()
        for (String key : map.keySet()) {
            System.out.println(map.get(key));
        }
        //Approach 3
        //By using EntrySet()
        for (Map.Entry<String, Integer> entrySetRef : map.entrySet()) {
            System.out.println("key:" + entrySetRef.getKey() + "-" + " Value:" + entrySetRef.getValue());
        }

        //for using iterator
        //using value
        for (Integer value : map.values()) {
            System.out.println("value:" + value);
        }

        //using java8
        map.forEach((key, value) -> {
            System.out.println(key + "-" + value);
        });
        //iterate using entrySet
        Iterator<Map.Entry<String, Integer>> iterator = map.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<String, Integer> entry = iterator.next();
            System.out.println(entry.getKey() + "-" + entry.getValue());
        }

        //iterate using keySet()
        Iterator<String> iterator2 = map.keySet().iterator();
        while (iterator2.hasNext()) {
            String key = iterator2.next();
            System.out.println(key + "-" + map.get(key));
        }

        //iterate using values
        Iterator<Integer> values = map.values().iterator();
        while (values.hasNext()) {
            Integer value = values.next();
            System.out.println(value);
        }

    }
}
