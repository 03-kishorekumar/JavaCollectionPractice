package com.practice.Map;

import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.function.Function;
import java.util.stream.Collectors;

public class countCharacterAlphabetically
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word to print the character Alphabetically : ");

        String str = sc.nextLine();

        Map<Character,Integer> map = new TreeMap<>();

        for (char ch : str.toCharArray())
        {
            if (map.containsKey(ch))
            {
                map.put(ch,map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }

        System.out.println(" Frequencies of character : " + map);
        map.forEach((k,v) -> System.out.println(k + " : " + v));

        // Java 8
        Map<Character,Long> frequencyMap = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        TreeMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println(" Frequencies of character (Java 8) : " + frequencyMap);
        frequencyMap.forEach((k,v) -> System.out.println(k + " : " + v));

    }
}
