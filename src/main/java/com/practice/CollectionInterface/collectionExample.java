package com.practice.CollectionInterface;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Scanner;

public class collectionExample
{
    public static  void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the size of the collection : ");

        int s = sc.nextInt();

        Collection<String> ls = new ArrayList<String>(s);

        System.out.println("Enter the elements of the collection : ");

        for (int i = 0 ; i < s ; i++)
        {
            ls.add(sc.next());
        }

        System.out.println("The elements are : " + ls );

//        ls.remove("kumar");
//        System.out.println("After removing 0th index : " + ls );

        Collection<String> obj = new ArrayList<String>();
        obj.add(new String("rahul"));
        obj.add(new String("ko"));

        System.out.println("The elements are : " + obj );

        // Adding the obj elements to ls elements
        ls.addAll(obj);

        System.out.println("The elements are : " + ls );

//        ls.removeAll(obj);
//        System.out.println("The elements are : " + ls );

        Iterator<String> it = ls.iterator();
        while(it.hasNext())
        {
            System.out.println(it.next());
        }
    }
}
