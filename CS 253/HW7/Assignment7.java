/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment7;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.reflect.Method;
import java.util.List;

@Retention(RetentionPolicy.RUNTIME)
@interface Test {
}

/**
 * This class contains test methods for verifying the functionality of a directed graph
 * implementation. The test cases involve creating a directed graph, adding vertices and
 * edges, and using shortest path algorithms such as single-source and all-pairs shortest
 * path algorithms. It also logs and prints the graph's state and shortest path computations.
 */
public class Assignment7 {
	/**
     * Test case for calculating the shortest path between two vertices in a directed graph.
     * This test creates a directed graph, adds vertices and edges, and calls the shortest
     * path algorithm between two specific vertices, printing the results and the queue's log.
     */
	@Test
	public static void Q1A() {
		// Create a new directed graph
		DirectedGraph<String, Double> g = new DirectedGraph<>();

		// Add vertices to the graph
		g.addVertex("A");
		g.addVertex("B");
		g.addVertex("C");
		g.addVertex("D");
		g.addVertex("E");
		g.addVertex("F");
		
		// Add edges between vertices with weights
		g.addEdge(new Edge<>("A", "B", 3.0));
		g.addEdge(new Edge<>("A", "E", 10.0));
		g.addEdge(new Edge<>("A", "F", 9.0));
		g.addEdge(new Edge<>("B", "C", 1.0));
		g.addEdge(new Edge<>("B", "D", 4.0));
		g.addEdge(new Edge<>("C", "A", 4.0));
		g.addEdge(new Edge<>("C", "F", 1.0));
		g.addEdge(new Edge<>("D", "E", 3.0));
		g.addEdge(new Edge<>("F", "E", 2.0));
		
		// Print the graph's structure
		System.out.println(g);
		
		String source = "A";
		String destination = "D";
		// Call the shortest path algorithm to find the path between A and D
		System.out.println("Shortest path from " + source + " to " + destination + ":" + g.shortestPath(source, destination));
		System.out.println("Log:" + g.queue.getLog());
		
		source = "D";
		destination = "A";
		// Call the shortest path algorithm to find the path between D and A
		System.out.println("Shortest path from " + source + " to " + destination + ":" + g.shortestPath(source, destination));
		System.out.println("Log:" + g.queue.getLog());
	}
	
	/**
     * Test case for calculating the single-source shortest paths in a directed graph.
     * This test creates a directed graph, adds vertices and edges, and calls the shortest
     * path algorithm from a source vertex to all other vertices in the graph. The log of
     * the queue is printed, and the results are displayed for each path.
     */
	@Test
	public static void Q1B() {
		// Create a new directed graph
		DirectedGraph<String, Double> g = new DirectedGraph<>();

		// Add vertices to the graph
		g.addVertex("A");
		g.addVertex("B");
		g.addVertex("C");
		g.addVertex("D");
		g.addVertex("E");
		g.addVertex("F");
		
		// Add edges between vertices with weights	
		g.addEdge(new Edge<>("A", "B", 3.0));
		g.addEdge(new Edge<>("A", "E", 10.0));
		g.addEdge(new Edge<>("A", "F", 9.0));
		g.addEdge(new Edge<>("B", "C", 1.0));
		g.addEdge(new Edge<>("B", "D", 4.0));
		g.addEdge(new Edge<>("C", "A", 4.0));
		g.addEdge(new Edge<>("C", "F", 1.0));
		g.addEdge(new Edge<>("D", "E", 3.0));
		g.addEdge(new Edge<>("F", "E", 2.0));
		
		// Print the graph's structure
		System.out.println(g);
		
		String source = "A";
		// Call the shortest path algorithm to find paths from the source vertex
		List<Path<Vertex<String>>> paths = g.shortestPath(source);
		System.out.println("Log:" + g.queue.getLog());
		
		System.out.println("Single-source shortest path from " + source);
		// Print each shortest path found from the source vertex
		for (Path<Vertex<String>> path: paths) {
			System.out.println(path);
		}
	}
	
	/**
     * Test case for calculating all-pair shortest paths in a directed graph.
     * This test creates a directed graph, adds vertices and edges, and calls the
     * all-pairs shortest path algorithm. The results of the shortest paths between
     * all pairs of vertices are printed.
     */
	@Test
	public static void Q1C() {
		// Create a new directed graph
		DirectedGraph<String, Double> g = new DirectedGraph<>();

		// Create a new directed graph
		g.addVertex("A");
		g.addVertex("B");
		g.addVertex("C");
		g.addVertex("D");
		g.addVertex("E");
		g.addVertex("F");
		
		// Add edges between vertices with weights		
		g.addEdge(new Edge<>("A", "B", 3.0));
		g.addEdge(new Edge<>("A", "E", 10.0));
		g.addEdge(new Edge<>("A", "F", 9.0));
		g.addEdge(new Edge<>("B", "C", 1.0));
		g.addEdge(new Edge<>("B", "D", 4.0));
		g.addEdge(new Edge<>("C", "A", 4.0));
		g.addEdge(new Edge<>("C", "F", 1.0));
		g.addEdge(new Edge<>("D", "E", 3.0));
		g.addEdge(new Edge<>("F", "E", 2.0));
		
		// Print the graph's structure
		System.out.println(g);
		
		// Call the all-pair shortest path algorithm to find paths between all pairs
		List<Path<Vertex<String>>> paths = g.allPairShortestPaths();
		
		System.out.println("All-pair shortest paths");
		// Print each shortest path between all pairs of vertices
		for (Path<Vertex<String>> path: paths) {
			System.out.println(path);
		}
	}


	/**
     * Main method to run all tests in this class using reflection.
     * It identifies methods annotated with {@link Test} and executes them.
     */
	public static void main(String[] args) {
		Class<?> clazz = Assignment7.class;
		Method[] methods = clazz.getMethods();

		// Let's run all tests in this class
		for (Method method : methods) {
			Test isThisMethodTest = method.getAnnotation(Test.class);
			if (isThisMethodTest != null) {
				try {
					long start = System.currentTimeMillis();
					System.out.println("Running " + method.getName() + ":");
					method.invoke(null, null);
					long end = System.currentTimeMillis();
					System.out.println(method.getName() + " Done " + (end - start) + "[ms].");

				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		}
	}

}
