package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Scanner;

public class LinearSearchExample
{

    public static int linearSearch(int[] arr, int target)
    {
        for (int i=0; i<arr.length; i++)
        {
            if (arr[i] == target)
            {
                return i;
            }
        }
        return -1;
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

        System.out.println("Enter the target element to search : ");

        int target = sc.nextInt();

        int result = linearSearch(arr, target);

        if (result == -1)
        {
            System.out.println("Element not found");
        }
        else
        {
            System.out.println("Element found at index : " + result);
        }
    }
}
