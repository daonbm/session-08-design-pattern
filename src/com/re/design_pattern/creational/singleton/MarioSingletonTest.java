package com.re.design_pattern.creational.singleton;

public class MarioSingletonTest {

    public static void main(String[] args) {
        // Instantiating Singleton class with player 1
        MarioSingleton player01 = MarioSingleton.getInstance();

        // Instantiating Singleton class with player 2
        MarioSingleton player02 = MarioSingleton.getInstance();

        System.out.println(player01);
        System.out.println(player02);

        // Printing the hash code for above
        // players as declared
        System.out.println("Hashcode of player01 is "
                + player01.hashCode());
        System.out.println("Hashcode of player02 is "
                + player02.hashCode());

        // Condition check
        if (player01 == player02) {
            // Print statement
            System.out.println("Two objects point to the same " +
                    "memory location on the heap i.e, " +
                    "to the same object");
        } else {
            // Print statement
            System.out.println("Two objects DO NOT point to the " +
                    "same memory location on the heap");
        }
    }
}
