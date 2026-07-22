
public class Constructor {
	int id;
	String name;
	String branch;
	Constructor(int id,String name, String branch){
		this.id=id;
		this.name=name;
		this.branch=branch;
	}
	Constructor(int id)
	{
		this(id,"Unknown","Unknown");
	}
	Constructor(String name)
	{
		this(0,name,"Unknown");
	}
	Constructor(String name,String branch)
	{
		this(0,name,branch);
	}
	
void display()
{
	System.out.println("id:"+id+" "+"name:"+name+" "+"branch:"+branch);
}
}
