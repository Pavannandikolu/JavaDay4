package Task4;

public class FibonacciSeries {
	public static void main(String[] args) {
		int n=10;
		int a=0;
		int b=1;
		
		if(n<=0) {
			System.out.println("Please enter positive numbers");
		}
		
		if(n>=1) {
			System.out.print(a);
		}
		
		if(n>=2) {
			System.out.print(", "+b);
		}
		for(int i=2;i<n;i++) {
			int nextTerm=a+b;
			System.out.print(", "+nextTerm);
			a=b;
			b=nextTerm;
		}
	}
}
