package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class firstRepeatedDigit
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number to find the frequency of each number : ");

        String number = sc.nextLine();

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : number.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        System.out.println("\n Frequencies : " + map);

        map.forEach((k,v)->System.out.println(k+" : "+v));

        // first repeated digit
        for (char ch : number.toCharArray())
        {
            if (map.get(ch) > 1)
            {
                System.out.println("\n First repeated digit : " + ch);
                break;
            }
        }

        // Java 8
        Map<Character,Long> frequencyMap = number.chars()
                .mapToObj(ch -> (char) ch )
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                        )
                );

        System.out.println("\n Frequencies In Java 8 : " + frequencyMap);
        frequencyMap.forEach((s,count)->System.out.println(s+" : "+count));

        // Find first repeated digit
        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() > 1)
                .findFirst()
                .ifPresentOrElse(entry -> System.out.println("\n First repeated digit : " + entry.getKey()),
                        () -> System.out.println("\n No repeated digit found"));


    }
}
