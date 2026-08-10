package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countSpecialCharacters
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to find occurrence of special character : ");

        String sentence = sc.nextLine();

        Map<Character, Integer> map = new HashMap<>();

        for (char ch : sentence.toCharArray())
        {
            if (!Character.isLetterOrDigit(ch) && !Character.isWhitespace(ch))
            {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("\n Special Characters Frequencies : ");
        map.forEach((s, count) -> System.out.println(s + " " + count));

        // Java 8
        Map<Character,Long> frequencyMap = sentence.chars()
                .mapToObj(ch -> (char) ch)
                .filter(ch -> !Character.isLetterOrDigit(ch) && !Character.isDigit(ch))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println("\n Special Characters Frequencies (Java 8) : ");
        frequencyMap.forEach((ch, count) -> System.out.println(ch + " " + count));

        frequencyMap.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .ifPresentOrElse(entry -> System.out.println("Most frequent special character: " + entry.getKey() + " (count: " + entry.getValue() + ")"),
                        () -> System.out.println("No special characters found"));
    }
}
