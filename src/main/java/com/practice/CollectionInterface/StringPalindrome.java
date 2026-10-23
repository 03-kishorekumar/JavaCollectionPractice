package com.practice.CollectionInterface;

import java.util.Scanner;

public class StringPalindrome
{

    // Two Pointer approach
    public static boolean isPalindrome(String str)
    {
        str = str.toLowerCase();

        int left = 0;
        int right = str.length() - 1;

        while(left < right)
        {
            if (str.charAt(left) != str.charAt(right))
            {
                return false;
            }

            left++;
            right--;
        }

        return true;
    }


    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the String to check if it is palindrome or not : ");

        String str = sc.nextLine();

        System.out.println( str + "Is palindrome ? : " + isPalindrome(str));

        // StringBuilder Approach
        String reversed = new StringBuilder(str).reverse().toString();

        if (str.equals(reversed))
        {
            System.out.println(str + " is palindrome using StringBuilder.reverse() method");
        }
        else
        {
            System.out.println(str + " is not palindrome using StringBuilder.reverse() method");
        }


    }
}
