package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class frequencyNumbers
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the numbers : ");

        String input = sc.nextLine();

        Map<Integer, Integer> frequencyMap = new HashMap<>();

        // Method 1
//        for (char ch : input.toCharArray())
//        {
//            // converting character to digit as ASCII values
//            int digit = ch - '0';
//
//            if (frequencyMap.containsKey(digit))
//            {
//                frequencyMap.put(digit, frequencyMap.get(digit) + 1);
//            }
//
//            else
//            {
//                frequencyMap.put(digit, 1);
//            }
//        }

        // Method 2
        for (char ch : input.toCharArray())
        {
            // converting character to digit as ASCII values
            int digit = ch - '0';

            frequencyMap.put(digit, frequencyMap.getOrDefault(digit, 0) + 1);

        }

        System.out.println(frequencyMap);

        System.out.println("\n Number frequency");

        // Method 1
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet())
//        {
//            System.out.println(entry.getKey() + " : " + entry.getValue());
//        }

        // Method 2
        frequencyMap.forEach((s, count) -> System.out.println(s + " : " + count));

        // Method 1
        // Only digits with frequency greater than 1 are printed.
//        System.out.println("\n Digits appearing more than once:");
//
//        for (Map.Entry<Integer, Integer> entry : frequencyMap.entrySet())
//        {
//            if (entry.getValue() > 1)
//            {
//                System.out.println(entry.getKey() + " : " + entry.getValue());
//            }
//        }

        // Method 2
        System.out.println("\n Digits appearing more than once : ");
        frequencyMap.forEach( (s,count) ->
        {
            if (count > 1)
            {
                System.out.println(s + " : " + count);
            }

        });


        // Java 8
        Map<Character,Long> numberMap = input.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting())
                );
        numberMap.forEach((key, value) -> System.out.println(key + " : " + value));
        System.out.println("\n Digits appearing more than once : ");
        numberMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
    }
}
