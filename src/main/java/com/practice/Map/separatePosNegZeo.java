package com.practice.Map;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class separatePosNegZeo
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the list");

        int size = sc.nextInt();

        System.out.println("Enter the numbers to add in the List : ");

        List<Integer> ls = new ArrayList<>(size);

        for (int i = 0; i < size; i++)
        {
            ls.add(sc.nextInt());
        }

        System.out.println("Original List: " + ls);

        List<Integer> positiveList = new ArrayList<>();
        List<Integer> negativeList = new ArrayList<>();
        List<Integer> zeroList = new ArrayList<>();

        for (Integer number : ls)
        {
            if (number > 0)
            {
                positiveList.add(number);
            }
            else if (number < 0)
            {
                negativeList.add(number);
            }
            else
            {
                zeroList.add(number);
            }
        }

        System.out.println("Positive List: " + positiveList);
        System.out.println("Negative List: " + negativeList);
        System.out.println("Zero     : " + zeroList);


        // Java 8
        Map<String,List<Integer>> map = ls.stream()
                .collect(Collectors.groupingBy(
                        number -> {
                            if (number > 0)
                            {
                                return "Positive";
                            }
                            else if (number < 0)
                            {
                                return "Negative";
                            }
                            else
                            {
                                return "Zero";
                            }
                        }
                ));

        System.out.println("Positive : " +
                map.get("Positive"));

        System.out.println("Negative : " +
                map.get("Negative"));

        System.out.println("Zero     : " +
                map.get("Zero"));
    }
}
