import java.util.Scanner;

public class AscendingOrDescending {
	
	public static int ascendingOrdescending(int n)
	{
		boolean asc=true;
		boolean des=true;
		int prev=n%10;
		n=n/10;
		while(n>0)
		{
			int curr=n%10;
			if(curr+1!=prev)
			{
				asc=false;
			}
			if(curr-1!=prev)
			{
				des=false;
			}
			prev=curr;
			n=n/10;
		}
		if(asc||des)
		{
			return 0;
		}
		return 1;
	}

	public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a number");
	int number=sc.nextInt();

	int num=ascendingOrdescending(number);
	System.out.println(num);

	}

}
