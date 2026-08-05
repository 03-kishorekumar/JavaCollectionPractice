package com.practice.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class mostFrequentWord
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the sentence to find frequency of most occurred word : ");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        Map<String, Integer> wordCount = new HashMap<String,Integer>();

//        Method 1: Using containsKey and get
//        for (String word : words)
//        {
//            if (wordCount.containsKey(word))
//            {
//                wordCount.put(word, wordCount.get(word) + 1);
//            }
//            else
//            {
//                wordCount.put(word, 1);
//            }
//        }

        // Method 2 : Using getOrDefault
        for (String word : words)
        {
            wordCount.put(word, wordCount.getOrDefault(word, 0) + 1);
        }

        String mostFrequencyWord = "";
        int maxFrequency = 0;

        for (Map.Entry<String, Integer> entry : wordCount.entrySet())
        {
            if (entry.getValue() > maxFrequency)
            {
                maxFrequency = entry.getValue();
                mostFrequencyWord = entry.getKey();
            }
        }

        System.out.println("Most frequent word: " + mostFrequencyWord + " with frequency: " + maxFrequency);


        // Java 8
        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]", "");

        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        Collectors.counting()
                ));

        System.out.println("Frequency map: " + frequencyMap);

        Map.Entry<String,Long> f = frequencyMap.entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .orElse(null);

        System.out.println("Most frequent word: " + f.getKey() + " with frequency: " + f.getValue());


    }
}
