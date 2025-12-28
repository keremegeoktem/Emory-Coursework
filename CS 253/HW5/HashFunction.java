/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This is an abstract class representing a hash function.
 * A hash function is used to map a key of type T to an integer value
 * that can be used as an index in a hash table.
 * The class defines methods for obtaining and setting the modulus used in hashing,
 * as well as abstract methods for computing hash values.
 *
 * @param <T> the type of the key to be hashed
 */
public abstract class HashFunction<T> {
    
    /** The modulus used in the hash function */
    protected int m;

    /**
     * Returns the modulus used in the hash function.
     *
     * @return the modulus value
     */
    public int getModulus() {
        return m;
    }

    /**
     * Sets the modulus used in the hash function.
     * This value is typically used to ensure the hash value fits within
     * a specific range (for example, to map a key to a valid index in a hash table).
     *
     * @param m the modulus value to set
     */
    public void setModulus(int m) {
        this.m = m;
    }

    /**
     * Computes the hash value for a given key. 
     * This method must be implemented by subclasses to define a specific 
     * hashing mechanism for the key of type T.
     *
     * @param k the key to be hashed
     * @return the computed hash value as an integer
     */
    public abstract int hash(T k);

    /**
     * Computes the hash value for a given key, with consideration for the number of 
     * previous attempts (used in collision resolution, e.g., for open addressing in hash tables).
     * This method must be implemented by subclasses to define how the number of attempts 
     * affects the hashing process.
     *
     * @param k the key to be hashed
     * @param numAttempts the number of previous attempts for handling collisions
     * @return the computed hash value considering the number of attempts
     */
    public abstract int hash(T k, int numAttempts);
}
