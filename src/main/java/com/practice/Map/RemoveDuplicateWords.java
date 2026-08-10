package com.practice.Map;

import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.Scanner;
import java.util.Set;
import java.util.stream.Collectors;

public class RemoveDuplicateWords
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the sentence to remove duplicate words : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]" , "");

        String[] words = sentence.split("\\s+");

        Set<String> s = new LinkedHashSet<>();

        for (String word : words)
        {
            s.add(word);
        }

        System.out.println("\n Sentence after removing duplicate Words : ");

        for (String word : s)
        {
            System.out.print(word + " ");
        }

        // Java 8
        String result = Arrays.stream(sentence.split("\\s+"))
                .distinct()
                .collect(Collectors.joining(" "));

        System.out.println(result);

    }
}
