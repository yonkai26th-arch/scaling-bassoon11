package h3;

import java.util.Arrays;

public class H3_main {

	public static void main(String[] args) {
		int[] Test = {2,5,68,9,7,43,26,8,99,7};
		 System.out.println(Arrays.toString(mergeSort(Test)));
		
 
	}
	
	public static int[] mergeSort(int[] A) {
	    if (A.length <= 1) return A;

	    int mitte = A.length / 2;

	    int[] B = Arrays.copyOfRange(A, 0, mitte);
	    int[] C = Arrays.copyOfRange(A, mitte, A.length);

	    B = mergeSort(B);
	    C = mergeSort(C);

	    return merge(B, C);
	}
	
	public static int[] merge(int[] B, int [] C) {
		int[] ergebnis = new int[B.length + C.length];
		int i = 0, j = 0, k = 0;
		
		while (i < B.length && j < C.length) {
	        if (B[i] <= C[j]) ergebnis[k++] = B[i++];
	        else ergebnis[k++] = C[j++];
	    }
		
		while (i < B.length) ergebnis[k++] = B[i++];
		while (j < C.length) ergebnis[k++] = C[j++];
		return ergebnis;
	}
	

}
