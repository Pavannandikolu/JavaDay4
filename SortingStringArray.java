package Task4;
import java.util.*;
public class SortingStringArray {
	public static void main(String[] args) {
		String arr[]= {"red","blue","green","orange","pink","grey","maroon"};
		Arrays.sort(arr);
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		
	}
}
