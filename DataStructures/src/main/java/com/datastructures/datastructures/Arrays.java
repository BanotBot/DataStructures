/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.datastructures.datastructures;

/**
 *
 * @author Dell
 */


/**
 * @CreditToTheOwner https://www.codechef.com/
 * 
 * Data structures are used to organize and store data in a computer.
 * They help us keep our information in order and make it easy to use.
 * Think of data structures like different types of boxes or containers for your things.
 * 
 * 
 * ----------------------------------------------------------------------------
 * In Java, we use data structures to improve efficiency of our programs. 
 * They help us solve complex problems by organizing information in smart ways.
 * ----------------------------------------------------------------------------
 * 
 * 
 * -----------------------------------------------------------------------------
 * Types of Data Structures in Java
        In Java, we have two main types of data structures: built-in and custom. Let's look at each type:

        Built-in data structures:

        These are ready-made structures that come with Java
        You can use them right away without writing extra code
        Examples include:
            Arrays: Simple lists of items
            ArrayList: A list that can grow or shrink
            LinkedList: A chain of connected items
            HashMap: Stores pairs of information (like a word and its meaning)
            Custom data structures:

        These are structures you create yourself
        You make them when the built-in ones don't fit your needs
        * 
        Examples include:
            Stacks: Like a stack of plates
            Queues: Like a line of people waiting
            Trees: Like a family tree
            Graphs: Like a map of cities and roads
        * 
        In this article, we'll look at both built-in and custom data structures in Java.
        * We'll start with the simpler ones and move to more complex structures.
        For each data structure, we will also look at their implementations and time complexity.
 * 
 * 
 * 
 * 
 * 
 * -----------------------------------------------------------------
 * Arrays in Java
    Arrays are one of the simplest and most common data structures in Java. They are like a row of boxes where you can store things.
    What is an array?

    An array is a collection of items of the same type
    It stores items in order, one after another
    Each item has a number (called an index) to find it easily
    Arrays have a fixed size that doesn't change after creation
  * 
  * 
*/

public class Arrays {
    
    public static void main(String[] args) {
        int arr[] = new int[3];
        
        arr[0] = 1;
        arr[1] = 2;
        arr[2] = 3;
        
        for (int i = 0; i < arr.length; i++) {
            System.out.println("Number : " + (i) + " value of => " + arr[i]);
        }
        
    }
}
