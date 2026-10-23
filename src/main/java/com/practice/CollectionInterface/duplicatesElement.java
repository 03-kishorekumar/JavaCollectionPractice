package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class duplicatesElement
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the array : ");

        int length = sc.nextInt();

        int[] arr = new int[length];

        System.out.println("Enter the elements of the array : ");

        for (int i=0; i<length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : " + Arrays.toString(arr));

        Set<Integer> uniqueElements = new HashSet<>();
        Set<Integer> duplicateElements = new HashSet<>();

        for (int num : arr)
        {
            if (!uniqueElements.add(num))
            {
                duplicateElements.add(num);
            }
        }

        System.out.println(" Duplicates Elements are : " + duplicateElements);

        System.out.println(" Unique Elements are : " + uniqueElements);
    }
}
