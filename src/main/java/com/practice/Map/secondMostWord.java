package com.practice.Map;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class secondMostWord
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the sentence to find the 2nd most frequent word : ");

        String sentence = sc.nextLine();

        sentence = sentence.toLowerCase().replaceAll("[^a-zA-Z ]","");

        String[] words = sentence.split("\\s+");

        Map<String,Integer> map = new HashMap<>();

        for (String word : words)
        {
            if (map.containsKey(word))
            {
                map.put(word,map.get(word) + 1);
            }
            else
            {
                map.put(word,1);
            }
        }

        System.out.println("\n Frequencies of words : " + map);
        map.forEach((s,count) -> System.out.println(s + " " + count));

        List<Integer> frequencies = new ArrayList<>(map.values());
        Collections.sort(frequencies, Collections.reverseOrder());
        System.out.println("\n Frequencies in descending order : " + frequencies);

        if (frequencies.size() < 2)
        {
            System.out.println("No second most frequent word");
            return;
        }

        int secondMaxFrequency = frequencies.get(1);
        System.out.println("Second Most Frequent Word:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue() == secondMaxFrequency) {
                System.out.println(entry.getKey() + " : " + entry.getValue());
            }
        }


        // Java 8
        Map<String,Long> frequencyMap = Arrays.stream(words)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.counting()
                        )
                );

        System.out.println("\n Frequencies of words : " + map);
        map.forEach((s,count) -> System.out.println(s + " " + count));

        // Find secondHighest frequency
        Optional<Long> secondHighest = frequencyMap.values()
                .stream()
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();


        if (secondHighest.isPresent())
        {
            System.out.println("Second Most Frequent Word:");

            frequencyMap.entrySet()
                    .stream()
                    .filter(entry -> entry.getValue().equals(secondHighest.get()))
                    .forEach(entry -> System.out.println(entry.getKey() + " : " + entry.getValue()));
        }
        else
        {
            System.out.println("No second most frequent word.");
        }

    }
}
