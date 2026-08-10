package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countFrequencyVowel
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the sentence to find frequency of vowel : ");

        String word = sc.nextLine().toLowerCase();

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : word.toCharArray())
        {
            // Check if the character is a vowel
            if ("aeiou".indexOf(ch) != -1)
            {
                if (map.containsKey(ch)) {
                    map.put(ch, map.get(ch) + 1);
                } else {
                    map.put(ch, 1);
                }
            }
        }
        System.out.println("\n Vowel Frequencies : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));


        // Java 8
        // chars() converts a String into an IntStream
        Map<Character,Long> frequencyMap = word.chars() // chars() - returns IntStream.Each character is represented by its ASCII/Unicode value.always returns integer values.
                .mapToObj(ch -> (char) ch)  // every integer is converted back into character.
                .filter(ch -> "aeiou".indexOf(ch) !=-1)     // keeps only vowels.
                .collect(Collectors.groupingBy(     // converts stream into collection as a Map.
                        Function.identity(),    // groups elements by themselves
                        Collectors.counting()   // counts how many elements belong to each group.
                        )
                );
        System.out.println("\n Vowel Frequencies : ");
        frequencyMap.forEach((k,v) -> System.out.println(k + " : " + v));
    }
}
