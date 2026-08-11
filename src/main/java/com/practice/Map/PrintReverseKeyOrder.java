package com.practice.Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

public class PrintReverseKeyOrder
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the no of entries : ");

        int n = sc.nextInt();

        TreeMap<Integer, String> map = new TreeMap<>();

        for (int i=0; i<n; i++)
        {
            System.out.println("Enter the key : ");
            Integer key = sc.nextInt();

            System.out.println("Enter the value : ");
            String value = sc.nextLine();

            map.put(key,value);
        }

        System.out.println("Frequencies of map : " + map);
        map.forEach((k,v) -> System.out.println(k + " " + v));

        System.out.println("Reverse order of keys : ");
        for (Map.Entry<Integer, String> entry : map.descendingMap().entrySet())
        {
            System.out.println(entry.getKey() + " " + entry.getValue());
        }

        // Java 8
        map.entrySet()
                .stream()
                .sorted(Map.Entry.<Integer,String>comparingByKey().reversed())
                .forEach(entry -> System.out.println(entry.getKey() + " " + entry.getValue()));
    }
}
