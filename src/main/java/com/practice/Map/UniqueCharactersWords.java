package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class UniqueCharactersWords
{
    public static  void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word to find the duplicate Characters : ");

        String word = sc.nextLine();

        Map<Character,Integer> map = new HashMap<>();

        for (char ch : word.toCharArray())
        {
            if (!Character.isWhitespace(ch))
            {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        System.out.println("\n Unique Characters ");

        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println(entry.getKey());
            }
        }

        System.out.println("Enter the sentence to find the duplicate Words : ");

        String sentence = sc.nextLine();

        // This line replaces all non-alphabetical and non-space characters with an empty string, effectively removing them from the sentence.
        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");

        // This line splits the sentence into an array of words using whitespace as the delimiter.
        String[] words = sentence.split("\\s+");

        Map<String,Integer> wordMap = new HashMap<>();

        for (String w : words)
        {
            if (wordMap.containsKey(w))
            {
                wordMap.put(w,wordMap.get(w) + 1);
            }
            else
            {
                wordMap.put(w,1);
            }
        }

        System.out.println("\n Unique Words ");
        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            if (entry.getValue() == 1)
            {
                System.out.println(entry.getKey());
            }
        }

        // Java 8 - Unique Characters
        Map<Character,Long> uniqueCharMap = word.chars()
                .mapToObj(ch -> (char) ch)
                .filter( ch -> !Character.isWhitespace(ch))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println("\n Unique Characters ");
        uniqueCharMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .forEach(entry -> System.out.println(entry.getKey()));


        // Java 8 - Unique Words
        Map<String,Long> uniqueWordMap = Arrays.stream(words)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                ));

        System.out.println("\n Unique Words ");
        uniqueWordMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .forEach(entry -> System.out.println(entry.getKey()));

    }
}

