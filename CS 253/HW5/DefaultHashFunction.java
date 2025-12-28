/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class represents a default hash function used in the hash table. 
 * It extends the {@link HashFunction} class and provides hash computation 
 * methods for keys of type T. The default implementation supports hashing 
 * for integer keys, and linear probing is used for collision resolution 
 * (i.e., probing attempts in case of hash collisions).
 *
 * @param <T> the type of the key to be hashed
 */
public class DefaultHashFunction<T> extends HashFunction<T> {

    /**
     * Constructs a new {@code DefaultHashFunction} with the specified modulus (m).
     * 
     * @param m the modulus used for hash calculations
     */
    public DefaultHashFunction(int m) {
        setModulus(m);
    }

    /**
     * Computes the hash value for the given key.
     * Currently, only integer keys are supported, and the hash value is 
     * calculated by taking the modulus of the key with the modulus value (m).
     * 
     * @param k the key to be hashed
     * @return the computed hash value as an integer
     * @throws UnsupportedOperationException if the key type is not supported
     */
    @Override
    public int hash(T k) {
        if (k instanceof Integer) {
            return (int) k % m;
        }
        // TODO: Support other types
        else if(k instanceof String){
            int intOfString = 0;
            String stringOfK = (String)k;
            for(int i = 0; i < stringOfK.length(); i++){
                intOfString+= (int)stringOfK.charAt(i);
            }
            return intOfString % m;
        }
        throw new UnsupportedOperationException("Hashing not supported for this key type.");
    }

    /**
     * Computes the hash value for the given key and takes into account the number 
     * of previous probing attempts (used for linear probing in open addressing).
     * The method returns a new hash value based on the original hash value and the 
     * number of attempts.
     * 
     * @param k the key to be hashed
     * @param numAttempts the number of probing attempts made so far
     * @return the computed hash value after considering the number of attempts
     */
    @Override
    public int hash(T k, int numAttempts) {
        // Linear probing: Adjust the hash value by the number of attempts.
        return (hash(k) + numAttempts) % m;
    }
}
