
public class SwapTwoNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int a = 20;
		int b = 10;
		int t=0;
		
		/*
		 a=a+b; b=a-b; a=a-b;
		 System.out.println("a value is :"+a);
		 System.out.println("b value is :"+b);
		 */
		
		
		/*
		a = a * b;
		b = a / b;
		a= a / b;
		System.out.println("a value is :" + a);
		System.out.println("b value is :" + b);
		*/
		
		t=a;
		a=b;
		b=t;
		System.out.println("a value is :" + a);
		System.out.println("b value is :" + b);
		
	}

}
