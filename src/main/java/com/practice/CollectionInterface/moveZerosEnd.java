package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Scanner;

public class moveZerosEnd
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the array : ");

        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter the elements in an array : ");

        for (int i=0; i<size; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println(" The elements in an array are : " + Arrays.toString(arr));

        // Two pointers Approach
        int index = 0;

        for (int num : arr)
        {
            if(num !=0)
            {
                arr[index++] = num;
            }
        }

        while (index < size)
        {
            arr[index++] = 0;
        }

        System.out.println(" The elements in an array after moving zeros to the end are : " + Arrays.toString(arr));


        // Using Swapping Approach
        int j = 0;

        for (int i=0; i<arr.length; i++)
        {
            if(arr[i] != 0)
            {
                int temp = arr[i];

                arr[i] = arr[j];

                arr[j] = temp;

                j++;
            }
        }

        System.out.println(" The elements in an array after moving zeros to the end are : " + Arrays.toString(arr));

    }
}
