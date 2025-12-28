/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Random;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

// This is a simplified version of org.junit.Test so that you don't need to worry about importing a third-party library.
@Retention(RetentionPolicy.RUNTIME)
@interface Test {
}

/**
 * This class provides various test cases to assess the functionality of different hash table
 * implementations, including chaining and open addressing with various hashing strategies.
 * It generates random data and tests insertion, deletion, searching, and rehashing functionality
 * for different types of hash tables.
 * 
 * <p>The test cases are annotated with {@link Test} to indicate that they are test methods.</p>
 * 
 * <p>This class provides various implementations of hash tables with different collision resolution strategies,
 * such as Chaining, Open Addressing with Linear Probing, Polynomial Probing, and Double Hashing.</p>
 */
public class Assignment5 {
	/**
     * Generates a random string of the specified length using a predefined set of characters.
     * 
     * @param length the length of the generated string
     * @param seed the seed for the random number generator
     * @return a random string of the specified length
     */
	public static String generateRandomString(int length, int seed) {
		// Define the character set (you can customize this)
		String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
		Random random = new Random(seed);

		StringBuilder sb = new StringBuilder();
		for (int i = 0; i < length; i++) {
			// Randomly pick a character from the character set
			int index = random.nextInt(characters.length());
			sb.append(characters.charAt(index));
		}

		return sb.toString();
	}

	/**
     * Test case Q1A: Tests the insertion and search functionality of the Chaining hash table.
     * This test inserts several keys with random values, prints the hash table, and checks 
     * the presence of some keys in the table.
     */
	@Test
	public static void Q1A() {
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new Chaining<>(13);

		// Array of keys to insert into the Hash table with chaining
		int[] array = { 16, 74, 43, 18, 13, 66, 75, 12, 23, 5, 5 };
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

		// Keys to check for existence in the table
		int[] keysToFind = { 18, 19, 5, 66 };

		for (int k : keysToFind) {
			if (hashtable.contains(k)) {
				System.out.println("Key " + k + " is found. Its value is " + hashtable.get(k));
			} else {
				System.out.println("Key " + k + " is not found.");
			}
		}
	}

	/**
     * Test case Q1B: Tests the insertion and deletion functionality of the Chaining hash table.
     * This test inserts keys, deletes a few of them, and then prints the hash table before and after deletion.
     */
	@Test
	public static void Q1B() {
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new Chaining<>(13);

		// Array of keys to insert into the Hash table with chaining
		int[] array = { 16, 74, 43, 18, 13, 66, 75, 12, 23, 5, 5 };
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

		// Keys to delete from the table
		int[] delArray = { 16, 5, 13, 75 };
		for (int k : delArray) {
			hashtable.remove(k);
		}
		System.out.println(hashtable.getClass().getName() + " after deleting" + Arrays.toString(delArray) + ":");
		hashtable.printTable();
	}

	/**
     * Test case Q1C: Tests the insertion functionality of the Chaining hash table with String keys.
     * This test uses random strings as keys and inserts them into the hash table.
     */
	@Test
	public static void Q1C() {
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<String, Double> hashtable = new Chaining<>(13);

		// TODO: Implement HashFunction to support String type key
		// Array of keys to insert into the hash table
		Object[] array = rnd.ints(11).mapToObj(x -> generateRandomString(3, x)).toArray();
		for (Object k : array) {
			hashtable.put((String) k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();
	}

	/**
     * Test case Q1D: Tests the rehashing functionality of the Chaining hash table.
     * This test inserts a number of keys, performs rehashing, and prints the hash table before and after rehashing.
     */
	@Test
	public static void Q1D() {
		int initalTableSize = 13;

		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new Chaining<>(initalTableSize);

		// Array of keys to insert into the Hash table with chaining
		int[] array = rnd.ints(initalTableSize * 2, 0, 50).toArray();
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

		// Let's do rehashing
		hashtable.rehashing(initalTableSize * 2);
		System.out.println(hashtable.getClass().getName() + " after rehashing:");
		hashtable.printTable();
	}

	@Test
	public static void Q2A() {
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new OpenAddressing<>(13);

		// Array of keys to insert into the table
		int[] array = { 16, 74, 43, 18, 13, 66, 75, 12, 23, 5 };
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

		// Keys to check for existence in the table
		int[] keysToFind = { 18, 19, 5, 66 };

		for (int k : keysToFind) {
			if (hashtable.contains(k)) {
				System.out.println("Key " + k + " is found. Its value is " + hashtable.get(k));
			} else {
				System.out.println("Key " + k + " is not found.");
			}
		}
	}

	@Test
	public static void Q2B() {
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new OpenAddressing<>(13);

		// Array of keys to insert into the table
		int[] array = { 16, 74, 43, 18, 13, 66, 75, 12, 23, 5 };
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}

		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

		// Keys to delete from the table
		int[] delArray = { 16, 5, 13, 75 };
		for (int k : delArray) {
			hashtable.remove(k);
		}
		System.out.println(hashtable.getClass().getName() + " after deleting" + Arrays.toString(delArray) + ":");
		hashtable.printTable();
	}

	@Test
	public static void Q2C() {
		int initalTableSize = 11;
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new OpenAddressing<>(initalTableSize);
		
		// To do work this correctly, you need to implement rehashing()
		// Array of keys to insert into the hash table
		int[] array = rnd.ints(initalTableSize * 2, 0, 50).toArray();
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();
	}

	@Test
	public static void Q3A() {
		int initalTableSize = 11;
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new OpenAddressing<>(initalTableSize);

		// TODO: Bring your own Hash Function!
		// Implement polynomial probing: h(k) + c1*i + c2*i^2 + ...
		HashFunction<Integer> h = new PolynomialProbingHash<>(initalTableSize, 1);
		hashtable.setHashFunction(h);

		// Array of keys to insert into the hash table
		int[] array = rnd.ints(initalTableSize * 2, 0, 50).toArray();
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();

	}

	@Test
	public static void Q3B() {
		int initalTableSize = 11;
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable = new OpenAddressing<>(initalTableSize);

		// TODO: Bring your own Hash Function!
		// Implement double hashing: check our slide.
		HashFunction<Integer> h = new DoubleHash<>(initalTableSize);
		hashtable.setHashFunction(h);

		// Array of keys to insert into the hash table
		int[] array = rnd.ints(initalTableSize * 2, 0, 50).toArray();
		for (int k : array) {
			hashtable.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println(hashtable.getClass().getName() + ":");
		hashtable.printTable();
	}

	@Test
	public static void Q3C() {
		int initalTableSize = 171;
		Random rnd = new Random(1); // Initialize random number generator with a fixed seed
		HashTable<Integer, Double> hashtable1 = new OpenAddressing<>(initalTableSize);
		HashTable<Integer, Double> hashtable2 = new OpenAddressing<>(initalTableSize);

		// Compare two hashing
		HashFunction<Integer> h1 = new PolynomialProbingHash<>(initalTableSize, 1);
		hashtable1.setHashFunction(h1);
		HashFunction<Integer> h2 = new DoubleHash<>(initalTableSize);
		hashtable2.setHashFunction(h2);

		// Array of keys to insert into the hash table
		int[] array = rnd.ints(initalTableSize * 2, 0, 1000).toArray();
		for (int k : array) {
			hashtable1.put(k, rnd.nextDouble()); // Insert each key with a random value
			hashtable2.put(k, rnd.nextDouble()); // Insert each key with a random value
		}
		System.out.println("# colissions");
		System.out.println(h1.getClass().getSimpleName() + ":" + hashtable1.getCollisions());
		System.out.println(h2.getClass().getSimpleName() + ":" + hashtable2.getCollisions());
	}

	/**
     * Main method to run all tests in this class using reflection.
     * It identifies methods annotated with {@link Test} and executes them.
     */
	public static void main(String[] args) {
		Class<?> clazz = Assignment5.class;
		Method[] methods = clazz.getMethods();

		// Let's run all tests in this class
		for (Method method : methods) {
			Test isThisMethodTest = method.getAnnotation(Test.class);
			if (isThisMethodTest != null) {
				try {
					long start = System.currentTimeMillis();
					System.out.println("Running " + method.getName() + ":");
					method.invoke(null, null);
					long end = System.currentTimeMillis();
					System.out.println(method.getName() + " Done " + (end - start) + "[ms].");

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

}
