/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment5;

/**
 * This class implements a hash table using open addressing for collision resolution. 
 * It extends the {@link HashTable} class and overrides necessary methods for inserting, 
 * retrieving, and deleting key-value pairs. Open addressing resolves collisions by 
 * probing to find the next available slot within the table, rather than using linked lists 
 * like chaining. Linear probing is used to find an available slot during collision resolution.
 *
 * <p>In open addressing, each slot in the table can hold at most one entry. When a collision occurs, 
 * the algorithm probes the table for the next available slot using a specified probing function, 
 * typically linear or quadratic probing. This class uses linear probing where the probing attempts 
 * are incremented sequentially.</p>
 * 
 * @param <K> the type of keys in the hash table
 * @param <V> the type of values in the hash table
 */
public class OpenAddressing<K, V> extends HashTable<K, V> {

    /**
     * Constructs a new hash table using open addressing with the default number of slots (11) and 
     * the default load factor threshold (0.75).
     */
    public OpenAddressing() {
        super();
    }

    /**
     * Constructs a new hash table using open addressing with the specified number of slots and 
     * the default load factor threshold (0.75).
     *
     * @param numSlot the number of slots in the hash table
     */
    public OpenAddressing(int numSlot) {
        super(numSlot);
    }

    /**
     * Inserts a new key-value pair into the hash table using open addressing. If the key already exists, 
     * the old value is replaced with the new one. If the key does not exist, the algorithm probes for the 
     * next available slot (linear probing) and inserts the new entry there. If the table reaches its full 
     * capacity, it will trigger the rehashing process.
     *
     * @param key the key to insert or update
     * @param value the value associated with the key
     * @return the old value associated with the key, or null if the key is new
     */
    @Override
    public V put(K key, V value) {
        // Check if the table is full and needs rehashing
        if (size >= numSlots*loadFactorThreshold){
            rehashing();
        }
        int j = 0; // Initial probe attempt
        int idx = h.hash(key, j); // Calculate the hash index based on the number of probes
        int tombstoneIndex = -1;

        // Linear probing to find an available slot
        while (table[idx] != null) {
            if (table[idx] != DELETED && table[idx].key.equals(key)) {
                // If the key already exists, replace the old value and return the old value
                V old = table[idx].value;
                table[idx].value = value;
                return old;
            }
            if(table[idx] == (DELETED) && tombstoneIndex == -1){
                tombstoneIndex = idx; //Tracks the first tombstone
            }

            j++; // Increment the probe attempt
            idx = h.hash(key, j); // Recalculate the index after incrementing the attempt count

            // Prevent infinite loops in case of a malfunctioning hash function or table issues
            if (j > numSlots * 1000) {
                throw new RuntimeException("Taking too much time. It must be an infinite loop.");
            }
        }

        // Insert the new entry into the table
        if(tombstoneIndex != -1){
            table[tombstoneIndex] = new Entry<>(key,value);
        }
        else{
            table[idx] = new Entry<>(key, value);
        }
        size++;
        return null;
    }

    /**
     * Inserts a new key-value pair into the hash table only if the key is not already present.
     * If the key already exists, the old value is returned without updating the entry.
     * This method is not yet implemented.
     * 
     * @param key the key to insert
     * @param value the value associated with the key
     * @return the old value associated with the key if it exists, otherwise null
     */
    @Override
    public V putIfAbsent(K key, V value) {
        // This method is not yet implemented
        if(size >= numSlots*loadFactorThreshold){
            rehashing();
        }
        int j = 0;
        int idx = h.hash(key,j);
        int tombstoneIndex = -1;

        while(table[idx] != null){
            if(table[idx] != DELETED && table[idx].key.equals(key)){
                return table[idx].value;
            }

            if(table[idx] == DELETED && tombstoneIndex == -1){
                tombstoneIndex = idx;
            }

            j++;
            idx = h.hash(key,j);

            if (j > numSlots * 1000) {//Copied this from your put methods to avoid infinite loops
                throw new RuntimeException("Taking too much time. It must be an infinite loop.");
            }
        }

        if(tombstoneIndex != -1){
            table[tombstoneIndex] = new Entry<>(key,value);
        }

        else{
            table[idx] = new Entry<>(key,value);
        }

        size++;
        return null;
    }

    /**
     * Checks if a given key exists in the hash table using open addressing.
     * This method is not yet implemented.
     * 
     * @param key the key to search for
     * @return true if the key exists in the table, otherwise false
     */
    @Override
    public boolean contains(K key) {
        // This method is not yet implemented
        int j = 0;
        int idx = h.hash(key,j);

        while(table[idx] != null){
            //something here
            if(table[idx] != DELETED && table[idx].key.equals(key)){
                return true;
            }

            j++;
            idx = h.hash(key,j);
        }
        return false;
    }

    /**
     * Retrieves the value associated with the given key from the hash table.
     * This method is not yet implemented.
     * 
     * @param key the key whose associated value is to be returned
     * @return the value associated with the key, or null if the key does not exist
     */
    @Override
    public V get(K key) {
        // This method is not yet implemented
        int j = 0;
        int idx = h.hash(key,j);

        while(table[idx] != null){
            if(table[idx] != DELETED && table[idx].key.equals(key)){
                return table[idx].value;
            }
            j++;
            idx = h.hash(key,j);
        }
        return null;
    }

    /**
     * Removes the key-value pair associated with the given key from the hash table.
     * This method is not yet implemented.
     * 
     * @param key the key to be removed
     * @return the value that was associated with the key, or null if the key does not exist
     */
    @Override
    public V remove(K key) {
        // This method is not yet implemented
        int j = 0;
        int idx = h.hash(key, j);

        while(table[idx] != null){
            if(table[idx] != DELETED && table[idx].key.equals(key)){
                V removedValue = table[idx].value;
                table[idx] = (Entry<K,V>) DELETED;
                size--;
                return removedValue;
            }
            j++;
            idx = h.hash(key,j);
        }

        return null;
    }

    /**
     * Rehashes the hash table to accommodate more entries when the load factor exceeds the threshold.
     * This method should resize the table and re-insert the entries into the new table. This method is 
     * currently not implemented.
     */
    @Override
    public void rehashing() {
        // This method is not yet implemented
        numSlots *=2;
        rehashing(numSlots);
    }

    /**
     * Rehashes the hash table with the specified number of slots. This method should be used
     * when a custom number of slots is required during rehashing. This method is currently 
     * not implemented.
     * 
     * @param numSlots the number of slots to resize the hash table to
     */
    @Override
    public void rehashing(int numSlots) {
        // This method is not yet implemented
        Entry<K,V>[] originalTable = table;
        table = new Entry[numSlots];
        this.numSlots = numSlots;
        h.setModulus(numSlots);
        size = 0;

        for(int i = 0; i < originalTable.length; i++){
            Entry<K,V> entry = originalTable[i];
            if(entry != null && entry != DELETED){
                put(entry.key,entry.value);
            }
        }
    }
}
