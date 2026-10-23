package com.practice.CollectionInterface;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class missingElement
{
    // Using Hashset approach
    public static int findMissingNumber(int[] arr)
    {
        Set<Integer> set = new HashSet<>();

        for (int num : arr)
        {
            set.add(num);
        }

        for (int i=1; i<set.size();i++)
        {
            if (!set.contains(i)) {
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

        int missingNumber = findMissingNumber(arr);
        System.out.println("The missing number is : " + missingNumber);

    }

}
