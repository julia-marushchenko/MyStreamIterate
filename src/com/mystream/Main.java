/**
 *  Java program to create a Stream with adding 2 to each next element.
 */

package com.mystream;

import java.util.stream.Stream;

/**
 *  Main class.
 */
public class Main {

    // JVM entry point.
    public static void main(String[] args) {

        // Creating a stream with method iterate().
        Stream<Integer> myStream = Stream.iterate(2, n -> n + 2).limit(19);

        // Printing myStream to console.
        myStream.forEach(System.out::println);

    }
}
