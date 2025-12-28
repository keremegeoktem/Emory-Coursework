/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class extends {@link DefaultHashFunction} and implements a hash function 
 * that uses double hashing for collision resolution in a hash table. 
 * Double hashing is a method of collision resolution where two hash functions 
 * are used: one for computing the initial hash index, and another to compute 
 * the step size for subsequent probes. This reduces clustering compared to 
 * linear or quadratic probing.
 * 
 * <p>The probing function works as follows:</p>
 * 
 * <pre>
 *   hash(k, numAttempts) = (hash1(k) + numAttempts * hash2(k)) % m
 * </pre>
 * 
 * <p>Where:</p>
 * <ul>
 *   <li>hash1(k) is the first hash function, which computes the initial index of the key.</li>
 *   <li>hash2(k) is the second hash function, which determines the step size for probing.</li>
 *   <li>numAttempts is the number of probes attempted so far.</li>
 *   <li>m is the modulus (number of slots in the hash table).</li>
 * </ul>
 * 
 * @param <T> the type of the key being hashed
 */
public class DoubleHash<T> extends DefaultHashFunction<T> {

    /**
     * Constructs a new {@link DoubleHash} function with the specified modulus (number of slots).
     * 
     * @param m the modulus, representing the number of slots in the hash table
     */
    public DoubleHash(int m) {
        super(m);
    }

    /**
     * Computes the hash value of the given key using double hashing to resolve hash collisions.
     * This method calculates the index based on the first hash function, followed by adding the 
     * step size computed from the second hash function, scaled by the number of probing attempts.
     * 
     * <p>Currently, this method is not yet implemented.</p>
     * 
     * @param k the key to be hashed
     * @param numAttempts the number of attempts (probes) made so far to resolve the collision
     * @return the calculated hash value based on double hashing, or -1 if the method is not implemented
     */
    @Override
    public int hash(T k, int numAttempts) {
        // TODO: implement double hash
        int hash1 = (Math.abs(hash(k)) % (m-1)) +1;
        return (Math.abs(hash(k)) + numAttempts * hash1) % m;
    }
}
