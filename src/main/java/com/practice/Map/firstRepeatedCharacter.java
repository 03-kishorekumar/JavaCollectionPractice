package com.practice.Map;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class firstRepeatedCharacter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the word to find the first repeated Character : ");

        String str = sc.nextLine();

        Map<Character,Integer> map = new LinkedHashMap<>();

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

        System.out.println("Frequencies of character : " + map);
        map.forEach((s,count)-> System.out.println(s + " : " + count));

        for (Map.Entry<Character,Integer> entry : map.entrySet())
        {
            if (entry.getValue()>1)
            {
                System.out.println("First repeated word : " + entry.getKey());
                break;
            }
        }



        // Java 8
        Map<Character,Long> frequencyMap = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("Frequencies of character : " + map);
        map.forEach((s,count)-> System.out.println(s + " : " + count));


        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue()>1)
                .findFirst()
                .ifPresent(entry -> System.out.println("First repeated character : " + entry.getKey()));

    }
}
