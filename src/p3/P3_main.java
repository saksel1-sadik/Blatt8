package p3;

import java.util.*;

public class P3_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int[] a = {2,2,3,5};
		int[] b = {-1,-2,-3,3};
		
		String ausgabe = Arrays.toString(elementwiseMultiply(a, b));
		System.out.println(ausgabe);
		//System.out.println(Arrays.toString(elementwiseMultiply(a, b)));
		
		System.out.println(areOrthogonal(a,b));
	}
	
	/*
	 * Die Methode elementwiseMultiply bekommt zwei int Arrays übergeben 
	 * und multipliziert diese elementweise miteinander. 
	 * 
	 * Das Ergebnis soll in einem int Array gespeichert werden, welches die Methode zurückgibt. 
	 * 
	 * Das heißt: Das i-te Element des ersten Arrays wird mit dem i-ten Element des zweiten Arrays multipliziert 
	 * und das Ergebnis in das i-te Element des Rückgabe Arrays geschrieben. 
	 * 
	 * Sollten die beiden übergebenen Arrays nicht gleichlang sein, wird stattdessen ein leeres Array zurückgegeben.
	 *  
	 * Sie können davon ausgehen, dass die beiden übergebenen Arrays mindestens ein Element beinhalten.
	 */
	
	public static int[] elementwiseMultiply(int[] arr1, int[] arr2){
		if(arr1.length != arr2.length){
			int[] a = new int[0];
			return a;
		}
		
		int[] result = new int[arr1.length];
		for(int i = 0; i < arr1.length; i++){
			result[i] = arr1[i]*arr2[i];
		}
		return result;
		}
	
	/*
	 * Interpretieren Sie in dieser Teilaufgabe ein Array als einen Vektor eines Vektorraums. 
	 * Das heißt, jedes Array steht für einen Vektor. 
	 * 
	 * Die Methode areOrthogonal bekommt zwei int Arrays übergeben und gibt genau dann true zurück, 
	 * wenn die übergebenen Arrays orthogonal zueinander sind 
	 * (also das Skalarprodukt 0 ist).
	 *  
	 * Sie können davon ausgehen, dass die beiden übergebenen Arrays mindestens ein Element beinhalten.
	 */
	
	public static boolean areOrthogonal(int[] arr1, int[] arr2){
		int[] multiplied = elementwiseMultiply(arr1, arr2);
		int sum = 0;
		for(int i = 0; i < multiplied.length; i++){
			sum += multiplied[i];
		}
		return (sum == 0);
		}

}
