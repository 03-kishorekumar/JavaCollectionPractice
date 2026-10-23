package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class twoSum
{
    // Brute Force Approach
    public static int[] sum(int[] arr,int target)
    {
        for (int i=0; i< arr.length-1; i++)
        {
            for (int j = i+1; j< arr.length; j++)
            {
                if (arr[i] + arr[j] == target)
                {
                    return new int[]{i,j};
                }
            }
        }
        return new int[]{-1,-1};
    }

    // Optimal Approach using HashMap (Target - current element)
    public static int[] sumOptimal(int[] arr,int target)
    {
        // HashMap to store value and its index
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++)
        {
            int complement = target - arr[i];

            // Check if complement exists in map
            if (map.containsKey(complement))
            {
                return new int[]{map.get(complement), i};
            }

            // Store current value and index
            map.put(arr[i], i);
        }

        return new int[]{-1, -1};
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the length of the array : ");

        int length = sc.nextInt();

        System.out.println("Enter the elements of an array : ");

        int[] arr = new int[length];

        for (int i=0; i<length; i++)
        {
            arr[i] = sc.nextInt();
        }

        System.out.println("The array is : " + Arrays.toString(arr));

        System.out.println("Enter the target sum : ");

        int target = sc.nextInt();

        int[] result = sum(arr, target);
        System.out.println("The indices are : " + result[0] + " " + result[1]);

        int[] resultOptimal = sumOptimal(arr, target);
        System.out.println("The indices are : " + resultOptimal[0] + " " + resultOptimal[1]);
    }
}
