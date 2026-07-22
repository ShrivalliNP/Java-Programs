
public class parameterized_Constructor {
String name;
int id;
boolean flag;
	
	parameterized_Constructor(String n,int i)
	{
		name=n;
		id=i;
	}
	parameterized_Constructor(String n,int i,boolean b)
	{
		name=n;
		id=i;
		flag=b;
	}
	void display()
	{
		System.out.println("Name:"+name+",Id:"+id);
	}
	void display1()
	{
		System.out.println("Name:"+name+",Id:"+id+",flag:"+flag);
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		parameterized_Constructor p1=new parameterized_Constructor("shri",10);
		p1.display();
		parameterized_Constructor p2=new parameterized_Constructor("ndf",30,true);
		p2.display1();
	}

}
