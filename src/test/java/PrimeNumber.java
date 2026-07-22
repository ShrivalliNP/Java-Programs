
public class PrimeNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int num=11;
boolean isPrime=true;
if(num>1)
{
	for(int i=2;i<=num/2;i++)
	{
		if(num%i==0)
			isPrime=false;
		break;
	}
}
	

if(isPrime)
{
	System.out.println(" prime number");
}
else
{
	System.out.println("Not a prime number");
}
}
}

