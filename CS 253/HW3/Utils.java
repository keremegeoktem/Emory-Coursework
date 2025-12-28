/*
Kerem Ege Oktem
kerem.oktem@emory.edu - 2623261
THIS CODE IS MY OWN WORK , IT WAS WRITTEN WITHOUT CONSULTING
A TUTOR OR CODE WRITTEN BY OTHER STUDENTS - Kerem Ege Oktem
*/
package assignment3;

import java.lang.reflect.Type;

import java.util.Random;

public class Utils {
	public static <T> T[] createRandomArray(Type t, int size) {
		Random rand = new Random();
		if (Integer.class == t) {
			// TODO: create a random int array of the given size
			Integer[] arr = new Integer[size];

			for(int i = 0; i < size; i++){
				arr[i] = rand.nextInt(100);
			}

			return(T[]) arr;
		}
		else if (Double.class == t) {
			// TODO: create a random double array of the given size

			Double[] arr = new Double[size];

			for(int j = 0; j < size; j++){
				arr[j] = rand.nextDouble();
			}

			return (T[]) arr;
		}
		throw new UnsupportedOperationException("Not supported yet.");
	}
}
