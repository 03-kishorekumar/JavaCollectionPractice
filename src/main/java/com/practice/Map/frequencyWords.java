package com.practice.Map;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class frequencyWords
{

    public static  void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the Sentence to find frequency of each word : ");

        String sentence = sc.nextLine();

        String[] words = sentence.split(" ");

        Map<String,Integer> map = new HashMap<>();

        // Method 1
//        for (String word : words)
//        {
//            if(map.containsKey(word))
//            {
//                map.put(word,map.get(word) + 1);
//            }
//
//            else
//            {
//                map.put(word,1);
//            }
//        }

        // Method 2
        for (String word : words)
        {
            map.put(word,map.getOrDefault(word,0) + 1);
        }

        System.out.println(" Frequencies of each word is : " + map);

        System.out.println("\n Word Frequencies");

        for (Map.Entry<String,Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        // Java 8 forEach with lambda
        System.out.println("\n Using Java 8 forEach with lambda:");
        map.forEach( (key,value) -> System.out.println(key + " : " + value));

        // Java 8
        Map<String,Long> wordCount = Arrays.stream(sentence.split(" "))
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));

        System.out.println("\n Using Java 8 stream API:");
        wordCount.forEach((word, count) -> System.out.println(word + " : " + count));
    }
}
