/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This abstract class represents a hash table data structure that implements the {@link Map} interface.
 * The class supports open addressing for collision resolution and provides functionality for inserting,
 * retrieving, and removing key-value pairs. It also allows for custom hash functions.
 * 
 * @param <K> the type of keys in the hash table
 * @param <V> the type of values in the hash table
 */
public abstract class HashTable<K, V> implements Map<K, V> {

    /**
     * The marker object used to indicate deleted entries in the table.
     * This is used in open addressing to handle deleted slots without conflicts.
     */
    protected static final Entry<?, ?> DELETED = new Entry<>(null, null);

    /** The number of slots in the hash table. */
    protected int numSlots;

    /** The current number of key-value pairs in the hash table. */
    protected int size = 0;

    /** The number of collisions encountered during insertion. */
    protected int collisions = 0;

    /** The load factor threshold for rehashing the table. */
    protected double loadFactorThreshold;

    /** The hash function used for key-to-index conversion. */
    protected HashFunction<K> h;

    /** The underlying table array that stores the entries. */
    protected Entry<K, V>[] table;

    /**
     * Constructs a new hash table with the default number of slots (11) and a load factor threshold of 0.75.
     */
    public HashTable() {
        this(11);
    }

    /**
     * Constructs a new hash table with the specified number of slots and a load factor threshold of 0.75.
     * 
     * @param numSlots the number of slots in the table
     */
    public HashTable(int numSlots) {
        this(numSlots, 0.75);
    }

    /**
     * Constructs a new hash table with the specified number of slots and load factor threshold.
     * 
     * @param numSlots the number of slots in the table
     * @param loadFactorThreshold the load factor threshold for rehashing
     */
    public HashTable(int numSlots, double loadFactorThreshold) {
        this.numSlots = numSlots;
        this.loadFactorThreshold = loadFactorThreshold;
        table = new Entry[this.numSlots];
        setHashFunction(new DefaultHashFunction<>(numSlots));
    }

    /**
     * Sets the hash function used to compute hash values for keys.
     * 
     * @param func the hash function to be used
     */
    public void setHashFunction(HashFunction<K> func) {
        this.h = func;
    }

    /**
     * Returns a string representation of the hash table. Each index of the table is displayed, along with
     * the keys at that index (if any). If open addressing is used, the linked entries will be displayed.
     * 
     * @return a string representation of the hash table
     */
    public String toString() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < table.length; i++) {
            sb.append(i + " ");
            for (Entry<K, V> n = table[i]; n != null; n = n.next) {
            	if (n.key != null) {
            		sb.append("\t=>\t" + n.key);
            	}
            	else {
            		sb.append("\t=>\tDELETED");
            	}
            }
            sb.append("\n");
        }
        return sb.toString();
    }

    /**
     * Prints the string representation of the hash table to the console.
     */
    public void printTable() {
        System.out.println(this.toString());
    }

    /**
     * Returns the current number of key-value pairs in the hash table.
     * 
     * @return the size of the hash table
     */
    public int size() {
        return size;
    }

    /**
     * Returns the load factor of the hash table. The load factor is calculated as the ratio of
     * the number of entries to the number of slots in the table.
     * 
     * @return the current load factor
     */
    public double loadFactor() {
        return (double) size / (double) numSlots;
    }

    /**
     * Returns the number of collisions encountered during insertions into the hash table.
     * 
     * @return the number of collisions
     */
    public int getCollisions() {
        return collisions;
    }

    /**
     * Abstract method for rehashing the table when the load factor exceeds the threshold.
     * Subclasses must implement this method to handle rehashing (e.g., resizing the table and re-inserting entries).
     */
    public abstract void rehashing();

    /**
     * Abstract method for rehashing the table with a specified number of slots.
     * Subclasses must implement this method to handle rehashing with the given number of slots.
     * 
     * @param numSlots the number of slots for the new hash table
     */
    public abstract void rehashing(int numSlots);
}
