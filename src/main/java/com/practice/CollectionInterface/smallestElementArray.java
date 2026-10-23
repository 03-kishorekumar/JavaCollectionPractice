package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Scanner;

public class smallestElementArray
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the array : ");

        int length = sc.nextInt();

        System.out.println("Enter the numbers to find smallest element in an array : ");

        int[] arr = new int[length];

        for (int i=0; i<length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : " + Arrays.toString(arr));

        int min = arr[0];

        for (int nums : arr)
        {
            if (nums < min)
            {
                min = nums;
            }
        }

        System.out.println("The smallest element is : " + min);
    }
}
