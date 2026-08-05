package com.practice.Map;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class mapExample
{

    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the map");

        int size = sc.nextInt();

        Map<Integer,String> map = new HashMap<Integer,String>(size);

        for (int i=1; i<=size; i++)
        {
            System.out.print("Enter the Employee ID : " );
            int key = sc.nextInt();

            System.out.print("Enter the Employee Name : ");
            String name = sc.next();

            // Inserting Elements
            map.put( key, name);
        }

        System.out.println("Map Elements : " + map);


        // Inserting the new Elements
        System.out.println("Enter the Employee Id to add the name : ");
        int i = sc.nextInt();
        System.out.println("Enter the Employee Name to add the name : ");
        String n = sc.nextLine();
        map.put( i, n );
        System.out.println("Map Elements : " + map);


        // Removing Elements
        System.out.println("Enter the employee Id to remove : ");
        int r = sc.nextInt();
        map.remove(r);
        System.out.println("Map Elements : " + map);

        // Iterate through map
        for(Map.Entry elements : map.entrySet())
        {
            int key = (int) elements.getKey();

            String value = (String)  elements.getValue();

            System.out.println( key + " : " + value );
        }
    }
}
