package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class ElementFrequency
{
    public static void findFrequency(int[] arr)
    {
        Map<Integer,Integer> map = new HashMap<>();

        for (int num : arr)
        {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        System.out.println("Frequency of elements in the array : " );

        for (Map.Entry<Integer,Integer> entry : map.entrySet())
        {
            System.out.println("Element : " + entry.getKey() + " Frequency : " + entry.getValue());
        }
    }

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the array : ");

        int length = sc.nextInt();

        System.out.println("Enter the elements in an array : ");

        int[] arr = new int[length];

        for (int i=0; i<length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : " + Arrays.toString(arr));

        System.out.println("Finding the frequency of elements in the array : ");

        findFrequency(arr);

    }
}
