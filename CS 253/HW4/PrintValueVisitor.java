/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment4;

/**
 * A visitor class that prints the key and value of each node in a binary tree.
 * Implements the {@link Visitor} interface and defines behavior for visiting
 * each {@link TreeNode} in the tree. 
 * 
 * The visitor can optionally print only the key or both the key and value,
 * based on the {@code printValue} flag.
 * 
 * <p>
 * The delimiter for printing is set by the {@code delimiter} field, which defaults to a newline.
 * </p>
 * 
 * @param <K> the type of the key in the tree node
 * @param <V> the type of the value in the tree node
 */
public class PrintValueVisitor<K, V> implements Visitor<K, V> {
    
    /**
     * The delimiter string used to separate key-value pairs when printing.
     * The default delimiter is a newline ("\n").
     */
    String delimiter = "\n";
    
    /**
     * A flag indicating whether to print the value of each node along with the key.
     * If {@code false}, only the key will be printed.
     */
    boolean printValue = false;

    /**
     * Constructs a {@code PrintValueVisitor} with default settings.
     * The default delimiter is a newline, and the default behavior is to
     * print only the key (i.e., {@code printValue} is {@code false}).
     */
    public PrintValueVisitor() {
        // Default constructor
    }

    /**
     * Visits a {@link TreeNode} and prints its key and value, based on the {@code printValue} flag.
     * 
     * <p>
     * If {@code printValue} is {@code true}, both the key and value are printed, separated by a colon.
     * Otherwise, only the key is printed.
     * </p>
     * 
     * @param node the tree node to be visited
     */
    public void visit(TreeNode<K, V> node) {
        if (printValue) {
            System.out.print(node.key + ":" + node.value + delimiter); // Visit node and print key-value pair
        } else {
            System.out.print(node.key + delimiter); // Visit node and print only the key
        }
    }
}
