
public class Student {
	String name;
	String course;
	int id;
	Student(String name,String course, int id)
	{
		this.name=name;
		this.course=course;
		this.id=id;
	}
	Student(int id)
	{
		this("Unknown","Unknown",id);
	}
	Student(String name, String course)
	{
		this(name,course,0);
	}
	Student(String course)
	{
		this("Unknown",course,0);
	}
	void display()
	{
		System.out.println(id+" "+name+" "+course);
	}
}
