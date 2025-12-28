/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class represents an entry in a key-value store. 
 * It is used in various data structures like hash tables (for chaining) 
 * or linked lists. Each entry contains a key, a value, and a reference 
 * to the next entry in the sequence.
 *
 * @param <K> the type of the key
 * @param <V> the type of the value
 */
public class Entry<K, V> {

    /** The key associated with this entry */
    public K key;

    /** The value associated with this entry */
    public V value;

    /** The next entry in the chain */
    public Entry<K, V> next;

    /**
     * Constructs a new entry with the specified key and value.
     * The next reference is set to null, indicating that no entry follows
     * this one initially.
     *
     * @param key the key associated with this entry
     * @param value the value associated with this entry
     */
    public Entry(K key, V value) {
        this.key = key;
        this.value = value;
        this.next = null;
    }
}
