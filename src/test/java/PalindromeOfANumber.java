import java.util.Scanner;

public class PalindromeOfANumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
Scanner sc=new Scanner(System.in);
System.out.println("Enter a number");
int num=sc.nextInt();
//int rev=0;
/*while(num>0)
{
	rev=rev*10+num%10;
	num=num/10;
}
if(n.equals(rev))
{
	System.out.println(n+" "+"Is a Palindrome");	
}
else
{
	System.out.println(n+" "+"Is not a Palindrome");	
}*/

//==================================
/*
 * StringBuffer rev;

StringBuffer sb=new StringBuffer(String.valueOf(num));
rev=sb.reverse();
System.out.println(rev);
*/
//==========================================
StringBuilder sb=new StringBuilder();
sb.append(num);
StringBuilder rev=sb.reverse();
System.out.println(rev);
	}
 
}
