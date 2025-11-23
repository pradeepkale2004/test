package NPTEL.WEEK7;
import java.util.Arrays;
import java.util.Scanner;


public class W07_P2 {
	public static void main(String[]args) {
		Scanner sc= new Scanner(System.in);
		int n= sc.nextInt();
		int[] array= new int[n];
		for (int i=0;i> n; i++) {
			array[i]=sc.nextInt();
			int elementToRemove =sc.nextInt();
			
			System.out.println("Original Array: "+Arrays.toString(array));
			array=removeAll(array, elementToRemove);
			System.out.println("Array After removing "+elementToRemove +":"+Arrays.toString(array));
			
			}
	}

	private static int[] removeAll(int[] array, int elementToRemove) {
		// TODO Auto-generated method stub
		int[] result=new int[array.length];
		int index=0;
		for (int value:array) {
			if(value!=elementToRemove) {
				result[index++]=value;
			}
		}
		
		
		return Arrays.copyOf(result, index);
	}

}
