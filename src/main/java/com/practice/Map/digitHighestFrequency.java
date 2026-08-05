package com.practice.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class digitHighestFrequency
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to find the highest digit frequency : ");

        String number = sc.nextLine();

        Map<Character,Integer> map = new HashMap<>();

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
        System.out.println("\n Frequencies of map : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));

        char maxDigit = '\0';
        int maxFrequency = 0;

        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            if (entry.getValue() > maxFrequency)
            {
                maxFrequency = entry.getValue();
                maxDigit = entry.getKey();
            }
        }

        System.out.println("Highest frequency digit : " + maxDigit + " with frequency : " + maxFrequency);


        // Java 8
        Map<Character,Long> frequencyMap = number.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("\n Frequencies : " + frequencyMap);
        frequencyMap.forEach((s,count) -> System.out.println(s + " : " + count));

        System.out.println("\n Highest Frequency");
        frequencyMap.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresentOrElse(entry -> System.out.println("Highest frequency digit : " + entry.getKey() + " with frequency : " + entry.getValue()),
                        () -> System.out.println("No digits found"));


    }
}
