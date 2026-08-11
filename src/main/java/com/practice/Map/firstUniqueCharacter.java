package com.practice.Map;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class firstUniqueCharacter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the word to find the Unique character : ");

        String str = sc.nextLine();

        Map<Character, Integer> map = new LinkedHashMap<>();

        for (char ch : str.toCharArray())
        {
            if (map.containsKey(ch))
            {
                map.put(ch, map.get(ch) + 1);
            }
            else {
                map.put(ch, 1);
            }
        }

        System.out.println("Frequencies of characters : " + map);
        map.forEach((ch, freq) -> System.out.println(ch + " : " + freq));

        // Find first unique character
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            if (entry.getValue() == 1) {
                System.out.println("First unique character : " + entry.getKey());
                break;
            }
        }



        // Java 8 approach
        Map<Character,Long> frequencyMap = str.chars()
                .mapToObj(ch -> (char) ch)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("Frequencies of characters : " + frequencyMap);

        frequencyMap.entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1)
                .findFirst()
                .ifPresent(entry -> System.out.println("First unique character : " + entry.getKey()));

    }

}
