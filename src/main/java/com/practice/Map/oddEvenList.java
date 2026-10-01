package com.practice.Map;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.stream.Collectors;

public class oddEvenList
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

        // METHOD 1
        Map<Boolean, List<Integer>> map = ls.stream()
                .collect(Collectors.partitioningBy(s -> s % 2 == 0));

        List<Integer> ls1 = map.get(true);
        List<Integer> ls2 = map.get(false);

        System.out.println("Even numbers: " + ls1);
        System.out.println("Odd numbers: " + ls2);

        // METHOD 2
        List<Integer> evenList = ls.stream()
                .filter(s -> s % 2 == 0)
                .collect(Collectors.toList());

        List<Integer> oddList = ls.stream()
                .filter(s -> s % 2 != 0)
                .collect(Collectors.toList());

        System.out.println("Even numbers: " + evenList);
        System.out.println("Odd numbers: " + oddList);

        // METHOD 3 - Using traditional approach
        List<Integer> evenList2 = new ArrayList<>();
        List<Integer> oddList2 = new ArrayList<>();

        for (Integer num : ls)
        {
            if (num % 2 == 0)
            {
                evenList2.add(num);
            }
            else
            {
                oddList2.add(num);
            }
        }

        System.out.println("Even numbers: " + evenList2);
        System.out.println("Odd numbers: " + oddList2);
    }

}
