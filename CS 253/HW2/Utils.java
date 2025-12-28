/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/

package assignment2;

import java.lang.reflect.Type;
import java.util.Random;

public class Utils {
	public static <T> T[] createRandomArray(Type t, int size) {
		if (t.equals(Integer.class)) { //had to change this as it kept giving an error for being unable to use it for Type t
			//TODO: create a random int array of the given size
			Random random= new Random();
			Integer[] arr = new Integer[size];

			for(int i = 0; i < size; i++){
				arr[i] = random.nextInt(size);
			}
			return (T[]) arr;
			
		}
		else if (t.equals(Double.class)) { //had to change this as it kept giving an error for being unable to use it for Type t
			// TODO: create a random double array of the given size
			Random random= new Random();
			Double[] arr = new Double[size];

			for(int j = 0; j < size; j++){
				arr[j] = random.nextDouble();
			}
			return (T[]) arr;

		}
		throw new UnsupportedOperationException("Not supported yet.");
	}
}
