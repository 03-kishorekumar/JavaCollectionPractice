package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class frequencyCharacter
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Enter the String to find frequency of character : ");

        String str = sc.nextLine();

        Map<Character,Integer> map = new HashMap<>();

        // Method 1
        for(char ch :str.toCharArray())
        {
            if (map.containsKey(ch))
            {
                map.put(ch,map.get(ch)+1);
            }
            else
            {
                map.put(ch,1);
            }
        }

        // Method 2
//        for(char ch : str.toCharArray())
//        {
//                map.put(ch,map.getOrDefault(ch,0) + 1 );
//
//        }
//
//        System.out.println("The frequency of character : "+map);

        System.out.println("\n Character Frequencies");

        for(Map.Entry<Character,Integer> entry : map.entrySet())
        {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

    }
}
