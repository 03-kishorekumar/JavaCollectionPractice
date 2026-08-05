package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.Set;

public class IgnoreStopWords
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter sentence that no of words wants to ignore : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-z ]","");

        String[] words = sentence.split("\\s+");

        Set<String> stopWords = Set.of("the", "a", "an", "and", "or", "but", "in", "on", "at", "to", "for", "of", "with", "by");

        Map<String,Integer> map = new HashMap<>();

        System.out.println("Words after removing stop words : ");

        for (String word : words)
        {
            if (!stopWords.contains(word))
            {
                map.put(word,map.getOrDefault(word,0) + 1);
            }
        }

        System.out.println("\n Frequencies : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));

        String maxWord = "\0";
        int maxFrequency = 0;

        for (Map.Entry<String,Integer> entry : map.entrySet())
        {
            if (entry.getValue() > maxFrequency)
            {
                maxFrequency = entry.getValue();
                maxWord = entry.getKey();
            }
        }

        System.out.println("Maximum frequency word : " + maxWord + " : " + maxFrequency);




        // Java 8
        Map<String,Integer> frequencyMap = new HashMap<>();

    }
}
