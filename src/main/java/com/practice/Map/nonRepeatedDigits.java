package com.practice.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class nonRepeatedDigits
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the number : ");

        String number = sc.nextLine();

        Map<Character,Integer> map = new LinkedHashMap<>();

        // Method 1
        for (char ch : number.toCharArray())
        {
            if (map.containsKey(ch))
            {
                map.put(ch,map.get(ch) + 1);
            }
            else
            {
                map.put(ch,1);
            }
        }

        // Method 2
//        for (char ch : number.toCharArray())
//        {
//            map.put(ch,map.getOrDefault(ch,0)+1);
//        }
//        System.out.println(map);

        // Method 1
        System.out.println("\n Number Frequency");
        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Method 2
//        System.out.println("\n Number Frequency");
//        map.forEach((key,value) -> System.out.println(key + " : " + value));

        System.out.println("\n First Non Repeated Digits : ");
        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println(entry.getKey());
                break;
            }
        }

        // Method 2
//        System.out.println("\n First Non Repeated Digits : ");
//        for (char ch : number.toCharArray())
//        {
//            if (map.get(ch) == 1)
//            {
//                System.out.println(ch);
//                break;
//            }
//        }


        // Java 8
        Map<Character,Long> frequencyMap = number.chars()
                .mapToObj(ch -> (char) ch)  //
                .collect(Collectors.groupingBy(
                        Function.identity(),    // Grouping the elements
                        LinkedHashMap::new,     // Maintains Insertion order
                        Collectors.counting()   // Counting the occurrences
                        )
                );
        System.out.println("\n Frequencies : " + frequencyMap);

        System.out.println("\n First Non Repeated Digits : ");
        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst()
                .ifPresent(entry -> System.out.println(entry.getKey()));
    }
}
