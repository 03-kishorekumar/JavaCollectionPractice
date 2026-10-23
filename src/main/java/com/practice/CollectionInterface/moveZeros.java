package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Scanner;


public class moveZeros
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");

        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the elements of the array : ");

        for (int i=0; i<n; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The elements in the array : " + Arrays.toString(arr));

        int index = 0;

        for (int i=0; i< arr.length; i++)
        {
            if (arr[i] != 0)
            {
                arr[index] = arr[i];

                index++;
            }
        }

        while(index < arr.length)
        {
            arr[index] = 0;
            index++;
        }

        System.out.println(" The elements in the array after moving zeros to the end : " + Arrays.toString(arr));

    }
}
