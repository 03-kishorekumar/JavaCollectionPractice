package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class countUpLowLetters
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence to find the count of uppercase and lowercase letters: ");

        String sentence = sc.nextLine();

        Map<String,Integer> map = new HashMap<>();

        map.put("UPPERCASE",0);
        map.put("lowercase",0);

        for (char ch : sentence.toCharArray())
        {
            if (Character.isUpperCase(ch))
            {
                map.put("UPPERCASE",map.get("UPPERCASE") + 1);
            }
            else if (Character.isLowerCase(ch))
            {
                map.put("lowercase",map.get("lowercase") + 1);
            }
        }

        System.out.println("\n Result : ");
        map.forEach((k,v)-> System.out.println(k+" : "+v));


        // Java 8
        Map<String,Long> frequencyMap = sentence.chars()    // Converts string into IntStream.
                .mapToObj(ch -> (char) ch)  // Converts each ASCII/Unicode value back to Character.
                .filter(Character::isLetter)    // Keeps only alphabetic characters removes space, punctuation, etc.
                .collect(Collectors.groupingBy(     // Group into 2 categories: UPPERCASE and lowercase
                        ch -> Character.isUpperCase(ch) ? "UPPERCASE" : "lowercase",
                        Collectors.counting()
                        )
                );
        System.out.println("\n Result : ");
        frequencyMap.forEach((k,v)-> System.out.println(k+" : "+v));

    }
}
