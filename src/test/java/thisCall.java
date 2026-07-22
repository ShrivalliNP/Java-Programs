
public class thisCall {

	int x;
	int y;
	
	thisCall()
	{
		this(10,20);
		System.out.println("No argument constructor");
	}
	thisCall(int x,int y)
	{
		this.x=x;
		this.y=y;
		System.out.println("Parameterised constructor");
	}
	public static void main(String[] args)
	{
		thisCall t=new thisCall();
	}
}
