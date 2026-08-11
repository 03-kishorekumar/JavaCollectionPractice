package com.practice.Map;

import java.util.Arrays;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countPrintAlphabetically
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the sentence to print it in an alphabetical order : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");

        String[] words = sentence.split("\\s+");

        Map<String,Integer> map = new TreeMap<>();

        for (String word : words)
        {
            if (map.containsKey(word))
            {
                map.put(word,map.get(word)+1);
            }
            else
            {
                map.put(word,1);
            }
        }

        System.out.println("Frequencies for words : " + map);
        map.forEach((s,count)-> System.out.println(s + " : " + count));



        // Java 8
        Map<String,Long> frequencyMap = Arrays.stream(sentence.split("\\s+"))
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        TreeMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("Frequencies for words : " + map);
        map.forEach((s,count)-> System.out.println(s + " : " + count));

    }
}
