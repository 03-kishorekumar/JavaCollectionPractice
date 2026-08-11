package com.practice.Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class printDigitsSorted
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number of digits to sort : ");

        String digits = sc.nextLine();

        Map<Character,Integer> map = new TreeMap<>();

        for (char ch : digits.toCharArray())
        {
            map.put(ch,map.getOrDefault(ch,0)+1);
        }

        System.out.println("Frequencies of digits : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));

        // Java 8
        Map<Character,Long> frequencyMap = digits.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        TreeMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("Frequencies of digits : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));

    }
}
