import java.util.Scanner;

public class ReverseAString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a string");

		String str = sc.nextLine();
		
		 //String rev=""; 
		 /* int len = str.length(); for (int i = len-1; i >= 0; i--) {
		 * rev=rev+str.charAt(i); } System.out.println("Reversed string is: "+rev);
		 * 
		 * ============================== //String Builder*/
		 StringBuilder sb=new StringBuilder(str); 
		 StringBuilder rev=sb.reverse();
		 System.out.println("Reversed string is: "+rev);
		 
		// ==============================
		// String Buffer
		/*
		 * StringBuffer sb=new StringBuffer(str); StringBuffer rev=sb.reverse();
		 * System.out.println("Reversed string is: "+rev);
		 */


	}

}
