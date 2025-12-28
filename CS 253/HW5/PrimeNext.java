/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

import java.util.ArrayList;
import java.util.List;
import java.util.SortedMap;
import java.util.TreeMap;

public class PrimeNext {
	private static List<Integer> primes = new ArrayList<>();
	private static SortedMap<Integer, Boolean> sieve = new TreeMap<>();
	static int limitTried=100;

	private static void init() {
		sieve = new TreeMap<>();
		sieve.put(1, true);
		primes = new ArrayList<>();
	}
	
	static {
		init();
		generatePrimes(limitTried);
	}

    // Function to generate primes up to a certain limit using the Sieve of Eratosthenes
    private static List<Integer> generatePrimes(int limit) {
        // Initialize sieve
    	
        for (int i = sieve.lastKey(); i <= limit; i++) {
            if (!sieve.containsKey(i)) {
                primes.add(i);  // i is prime
                for (int j = i * i; j <= limit; j += i) {
                    sieve.put(j, true);  // Mark multiples of i as non-prime
                }
            }
        }
        return primes;
    }

    // Function to find the next prime after the given prime number
    public static int nextPrime(int num) {    	
        // Find the index of the given prime number
        for (int i = 0; i < primes.size(); i++) {
            if (primes.get(i) >= num) {
            	if (primes.size()==i+1)
            		break;
                return primes.get(i + 1); // The next prime is at the next index
            }
        }
        
        init();
        limitTried = limitTried*2;
        generatePrimes(limitTried);
        return nextPrime(num);
    }
    
    public static int previousPrime(int num) {    	
        // Find the index of the given prime number
        for (int i = 0; i < primes.size(); i++) {
            if (primes.get(i) >= num) {
            	if (primes.size()==i+1)
            		break;
                return primes.get(i - 1); // The next prime is at the next index
            }
        }
        
        init();
        limitTried = limitTried*2;
        generatePrimes(limitTried);
        return previousPrime(num);
    }

    public static void main(String[] args) {
        int prime = 11;  // Example input prime number
        int limit = 100;
        int next = prime;

        for (int i=next; i<limit; i=next) {
        	next = nextPrime(i);
        	System.out.println("The next prime number after " + i + " is " + next);
        }
    }
}
