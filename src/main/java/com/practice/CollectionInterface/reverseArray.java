package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Collections;
import java.util.Scanner;

public class reverseArray
{
    public static void reverse(int[] arr)
    {
        int start = 0;

        int end = arr.length - 1;

        while (start < end)
        {
            int temp = arr[start];

            arr[start] = arr[end];

            arr[end] = temp;

            start++;
            end--;
        }
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the array : ");

        int length = sc.nextInt();

        System.out.println("Enter the numbers to reverse an array : ");

        int[] arr = new int[length];

        for (int i=0; i<length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : " + Arrays.toString(arr));

        System.out.println("Reversing the array ...");

        reverse(arr);

        System.out.println("The reversed array is : " + Arrays.toString(arr));

        Collections.reverse(Arrays.asList(arr));

        System.out.println("The reversed array using Collections.reverse() is : " + Arrays.toString(arr));

    }

}
