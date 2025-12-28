/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class implements a hash table using chaining for collision resolution. 
 * It extends the {@link HashTable} class and overrides the necessary methods to handle 
 * insertion, retrieval, and deletion of key-value pairs using linked lists for each slot.
 * 
 * <p>In chaining, each slot of the hash table holds a linked list of entries that have the same hash index.
 * This class handles collision resolution by adding new entries to the end of the list for each slot.
 *
 * @param <K> the type of keys in the hash table
 * @param <V> the type of values in the hash table
 */
public class Chaining<K, V> extends HashTable<K, V> {

    /**
     * Constructs a new hash table using chaining with the default number of slots (11) and 
     * the default load factor threshold (0.75).
     */
    public Chaining() {
        super();
    }

    /**
     * Constructs a new hash table using chaining with a specified number of slots and 
     * the default load factor threshold (0.75).
     *
     * @param numSlot the number of slots in the hash table
     */
    public Chaining(int numSlots) {
        super(numSlots);
    }

    /**
     * Inserts a new key-value pair into the hash table. If the key already exists, 
     * the old value is replaced with the new value. If the key does not exist, a 
     * new entry is added at the appropriate position in the linked list at the computed hash index.
     * 
     * @param key the key to insert or update
     * @param value the value associated with the key
     * @return the old value associated with the key, or null if the key is new
     */
    @Override
    public V put(K key, V value) {
        // Compute the hash index for the given key
        int idx = h.hash(key);
        Entry<K, V> current = table[idx];

        // If the slot is empty, create a new entry and place it in the table
        if (current == null) {
            table[idx] = new Entry<>(key, value);
            size++;
            return null;
        }

        // Traverse the linked list at this index to find the key or an empty spot
        while (true) {
            if (key.equals(current.key)) {
                // If the key exists, replace the old value with the new one
                V old = current.value;
                current.value = value;
                return old;
            }
            if (current.next == null)
                break;

            current = current.next;
        }

        // Add the new entry at the end of the linked list
        current.next = new Entry<>(key, value);
        size++;
        return null;
    }

    /**
     * Inserts a new key-value pair into the hash table only if the key is not already present.
     * If the key already exists, the old value is returned without updating the entry.
     * If the key does not exist, a new entry is added at the appropriate position in the linked list.
     *
     * @param key the key to insert
     * @param value the value associated with the key
     * @return the old value associated with the key if it exists, otherwise null
     */
    @Override
    public V putIfAbsent(K key, V value) {
        // Compute the hash index for the given key
        if(size >= numSlots*loadFactorThreshold){
            rehashing();
        }
        int idx = h.hash(key);
        Entry<K, V> current = table[idx];

        // If the slot is empty, create a new entry and place it in the table
        if (current == null) {
            table[idx] = new Entry<>(key, value);
            size++;
            return null;
        }

        // Traverse the linked list at this index to find the key
        while (true) {
            if (key.equals(current.key)) {
                // If the key exists, return the old value without updating
                V old = current.value;
                return old;
            }
            if (current.next == null)
                break;

            current = current.next;
        }

        // Add the new entry at the end of the linked list
        current.next = new Entry<>(key, value);
        size++;
        return null;
    }

    /**
     * Checks if a given key exists in the hash table.
     * 
     * @param key the key to search for
     * @return true if the key exists in the table, otherwise false
     */
    @Override
    public boolean contains(K key) {
        // This method should check if the key exists in the hash table. 
        // Currently, it needs to be implemented.
        int idx = h.hash(key);

        if(table[idx] == null){
            return false;
        }

        else{
            Entry<K,V> elementOnList = table[idx];
            if(elementOnList != null && elementOnList.key.equals(key)){
                return true;
            }

            while(elementOnList!= null && !elementOnList.key.equals(key)){
                elementOnList = elementOnList.next;
                if(elementOnList != null && elementOnList.key.equals(key)){
                    return true;
                }
            }
        }
        return false;
    }

    /**
     * Retrieves the value associated with the given key from the hash table.
     * 
     * @param key the key whose associated value is to be returned
     * @return the value associated with the key, or null if the key does not exist
     */
    @Override
    public V get(K key) {
        // This method should retrieve the value for the given key.
        // Currently, it needs to be implemented.
        Entry<K,V> elementOnList = table[h.hash(key)];
        if(elementOnList != null && elementOnList.key.equals(key)){
            return elementOnList.value;
        }

        while(elementOnList != null && !elementOnList.key.equals(key)){
            elementOnList = elementOnList.next;
            if(elementOnList != null && elementOnList.key.equals(key)){
                return elementOnList.value;
            }
        }
        return null;
    }

    /**
     * Removes the key-value pair associated with the given key from the hash table.
     * 
     * @param key the key to be removed
     * @return the value that was associated with the key, or null if the key does not exist
     */
    @Override
    public V remove(K key) {
        // This method should remove the key-value pair from the hash table.
        // Currently, it needs to be implemented.
        int idx = h.hash(key);
        Entry<K,V> elementOnList = table[idx];
        Entry<K,V> previousElement = null;

        while(elementOnList != null){
            if(elementOnList.key.equals(key)){
                V removedValue = elementOnList.value;
                if(previousElement == null){
                    table[idx] = elementOnList.next;
                }

                else{
                    previousElement.next = elementOnList.next;
                }
                size--;
                return removedValue;
            }

            previousElement = elementOnList;
            elementOnList = elementOnList.next;
        }
        return null;
    }

    /**
     * Rehashes the hash table to accommodate more entries when the load factor exceeds the threshold.
     * This method should be implemented to resize the table and re-insert the entries into the new table.
     */
    @Override
    public void rehashing() {
        // This method should handle rehashing by resizing the table and reinserting entries.
        // Currently, it needs to be implemented.
        rehashing(size*2);
    }

    /**
     * Rehashes the hash table with the specified number of slots. This method should be used
     * when a custom number of slots is required during rehashing.
     * 
     * @param numSlots the number of slots to resize the hash table to
     */
    @Override
    public void rehashing(int numSlots) {
        // This method should handle rehashing by resizing the table to the specified number of slots.
        // Currently, it needs to be implemented.
        Entry<K,V>[] originalTable = table;
        table = new Entry[numSlots];
        this.numSlots = numSlots;
        h.setModulus(numSlots);
        size = 0;

        for(int i = 0; i < originalTable.length; i++){
            Entry<K,V> entry = originalTable[i];
            while(entry != null){
                put(entry.key, entry.value);
                entry = entry.next;
            }
        }
    }
}
