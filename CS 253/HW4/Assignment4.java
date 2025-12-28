/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment4;

import java.util.Random;

public class Assignment4 {

    /**
     * Q1A: This method inserts a set of keys into a binary search tree, prints all keys and their associated values,
     * and checks if certain keys exist in the tree.
     */
    public static void Q1A() {
        Random rnd = new Random(1); // Initialize random number generator with a fixed seed
        BinarySearchTree<Integer, Double> bst = new BinarySearchTree<>();

        // Array of keys to insert into the binary search tree
        int[] array = {16, 75, 43, 18, 13, 66, 75, 12, 23, 5};
        for (int k : array) {
            bst.insert(k, rnd.nextDouble()); // Insert each key with a random value
        }
        
        // Print all keys and values in the tree
        System.out.println("Print all keys and values");
        bst.printAll(true); // Print both keys and values

        // Keys to check for existence in the tree
        int[] keysToFind = {18, 19};
        
        for (int k : keysToFind) {
            // Check if the key exists in the tree
            if (bst.contains(k)) {
                System.out.println("Key " + k + " is found.");
            } else {
                System.out.println("Key " + k + " is not found.");
            }
        }
    }

    /**
     * Q1B: This method inserts a set of keys into a binary search tree, prints all keys and their associated values,
     * and checks if certain keys exist. Additionally, it retrieves the value associated with found keys.
     */
    public static void Q1B() {
        Random rnd = new Random(1); // Initialize random number generator with a fixed seed
        BinarySearchTree<Integer, Double> bst = new BinarySearchTree<>();

        // Array of keys to insert into the binary search tree
        int[] array = {16, 75, 43, 18, 13, 66, 75, 12, 23, 5};
        for (int k : array) {
            bst.insert(k, rnd.nextDouble()); // Insert each key with a random value
        }
        
        // Print all keys and values in the tree
        System.out.println("Print all keys and values");
        bst.printAll(true); // Print both keys and values

        // Keys to check for existence and retrieve their associated values
        int[] valuesToFind = {18, 19};
        
        for (int k : valuesToFind) {
            // Check if the key exists and retrieve its value
            if (bst.contains(k)) {
                System.out.println("Key " + k + " is found. Its value is " + bst.get(k));
            } else {
                System.out.println("Key " + k + " is not found.");
            }
        }
    }

    /**
     * Q1C: This method inserts a set of keys into a binary search tree, prints all keys and their associated values,
     * removes certain keys from the tree, and prints the updated tree after each removal.
     */
    public static void Q1C() {
        Random rnd = new Random(1); // Initialize random number generator with a fixed seed
        BinarySearchTree<Integer, Double> bst = new BinarySearchTree<>();

        // Array of keys to insert into the binary search tree
        int[] array = {16, 75, 43, 18, 13, 66, 75, 12, 23, 5};
        for (int k : array) {
            bst.insert(k, rnd.nextDouble()); // Insert each key with a random value
        }
        
        // Print all keys and values in the tree
        System.out.println("Print all keys and values");
        bst.printAll(true); // Print both keys and values

        // Keys to remove from the tree
        int[] keysToRemove = {74, 16};
        
        // Create a PrintValueVisitor to print the keys (without values) after removals
        PrintValueVisitor<Integer, Double> myPrinter = new PrintValueVisitor<>();
        myPrinter.delimiter = " ";  // Set the delimiter for printing
        myPrinter.printValue = false; // Print only the keys, not the values

        for (int k : keysToRemove) {
            bst.remove(k); // Remove the key from the tree
            System.out.println("After remove " + k);
            bst.preorder(bst.root, myPrinter); // Print the tree after removal using preorder traversal
            System.out.println();
        }
    }

    /**
     * The main method runs all three questions (Q1A, Q1B, and Q1C) as a series of steps to demonstrate 
     * the usage of the {@link BinarySearchTree} class.
     * 
     * <p>
     * This method will execute each of the questions in order, showing the results for the student to
     * examine.
     * </p>
     * 
     * @param args command-line arguments (not used)
     */
    public static void main(String[] args) {
        Q1A(); // Run Question 1A
        Q1B(); // Run Question 1B
        Q1C(); // Run Question 1C
    }
}
