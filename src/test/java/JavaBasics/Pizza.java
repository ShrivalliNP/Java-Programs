package JavaBasics;

public class Pizza {
String size;
boolean cheese;

Pizza(String size, boolean cheese)
{
	this.size=size;
	this.cheese=cheese;
	System.out.println(size+" "+"pizza with cheese"+" "+cheese);
}

//Default size  as "Medium"
Pizza(boolean cheese)
{
	this("Medium",cheese);
	System.out.println("Default size applied");
}

//Default cheese true
Pizza()
{
	this(true);
	System.out.println("Default cheese applied");
}

}
