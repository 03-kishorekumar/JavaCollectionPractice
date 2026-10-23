package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.Scanner;

public class BinarySearchExample
{
    public static int binarySearch(int[] arr, int target)
    {
        int left = 0;
        int right = arr.length - 1;

        while (left <= right)
        {
            int mid = left + (right - left) / 2;

            if (arr[mid] == target)
            {
                return mid;
            }
            else if (arr[mid] < target)
            {
                left = mid + 1;
            }
            else
            {
                right = mid - 1;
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

        int result = binarySearch(arr, target);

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
