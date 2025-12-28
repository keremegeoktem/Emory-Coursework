/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class extends {@link DefaultHashFunction} and implements a hash function 
 * with polynomial probing for collision resolution in a hash table. Polynomial probing 
 * uses a polynomial function to calculate the next index when resolving hash collisions, 
 * where the probing sequence depends on the number of attempts and predefined coefficients.
 * 
 * <p>The probing function calculates the new index using a polynomial function of the form:</p>
 * 
 * <pre>
 *   hash(k, numAttempts) = (hash(k) + c1 * numAttempts^1 + c2 * numAttempts^2 + ... + cn * numAttempts^n) % m
 * </pre>
 * 
 * <p>Where:</p>
 * <ul>
 *   <li>hash(k) is the initial hash value of the key.</li>
 *   <li>numAttempts is the number of probes or attempts for finding the next available slot.</li>
 *   <li>c1, c2, ..., cn are the coefficients provided during initialization.</li>
 *   <li>m is the modulus (number of slots) used for table sizing.</li>
 * </ul>
 * 
 * @param <T> the type of the key being hashed
 */
public class PolynomialProbingHash<T> extends DefaultHashFunction<T> {

    /**
     * The coefficients used in the polynomial function for probing.
     * These coefficients determine the behavior of the probing sequence.
     */
    int[] coefficients;

    /**
     * Constructs a new {@link PolynomialProbingHash} function with the specified modulus (number of slots)
     * and the given coefficients for the polynomial probing function.
     * 
     * @param m the modulus, representing the number of slots in the hash table
     * @param coefficients the coefficients used in the polynomial probing function
     */
    public PolynomialProbingHash(int m, int... coefficients) {
        super(m);
        this.coefficients = coefficients;
    }

    /**
     * Computes the hash value of the given key using polynomial probing to resolve hash collisions.
     * This method is responsible for calculating the index of the key based on the initial hash value 
     * and the polynomial formula for probing.
     * 
     * <p>Currently, this method is not yet implemented.</p>
     * 
     * @param k the key to be hashed
     * @param numAttempts the number of attempts (probes) made so far to resolve the collision
     * @return the calculated hash value based on polynomial probing, or -1 if the method is not implemented
     */
    @Override
    public int hash(T k, int numAttempts) {
        // TODO: implement polynomial probing
        return (Math.abs(hash(k)) + numAttempts*numAttempts) % m;
    }
}
