package Task4;
import java.util.*;
public class ConvertStringToInt {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
	// Integer to string
		System.out.println("Enter a number");
		int num=sc.nextInt();
		String str=Integer.toString(num);
		System.out.println(str);
	// Float to character
		System.out.println("Enter a float value");
		float val=sc.nextFloat();
		char ch=(char)val;
		System.out.println(ch);
		
	}
}