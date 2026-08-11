package com.practice.Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class smallestLargestKey
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the digits to find smallest and largest value in the digits : ");

        String digits = sc.nextLine();

        Map<Character,Integer> map = new TreeMap<>();

        for (char ch : digits.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        System.out.println("Frequencies of digits : " + map);
        map.forEach((s,count) -> System.out.println(s + " : " + count));

        System.out.println("Smallest key: " + ( (TreeMap<Character,Integer>) map) . firstKey() );
        System.out.println("Largest key: " + ( (TreeMap<Character,Integer>) map ) .lastKey() );

        // Java 8
        Map<Integer,String> frequencyMap = new TreeMap<>();

        System.out.println("Enter the number of entries : ");

        int n = sc.nextInt();

        for (int i = 0; i < n; i++)
        {
            System.out.println("Enter the key : ");
            int key = sc.nextInt();

            System.out.println("Enter the value : ");
            String value = sc.nextLine();

            frequencyMap.put(key,value);
        }

        System.out.println("Frequency Map : " + frequencyMap);
        frequencyMap.forEach((k,v) -> System.out.println(k + " : " + v));

        // smallest Key
        frequencyMap.entrySet()
                .stream()
                .min(Map.Entry.comparingByKey())
                .ifPresent(entry -> System.out.println("Smallest key: " + entry.getKey()));

        // largest Key
        frequencyMap.entrySet()
                .stream()
                .max(Map.Entry.comparingByKey())
                .ifPresent(entry -> System.out.println("Largest key: " + entry.getKey()));

    }
}
