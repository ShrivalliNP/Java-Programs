
public class BankAccount {
int acno;
String name;
double bal;
	BankAccount()
	{
		this(101);
	}
	BankAccount(int acno)
	{
		this(acno,"shree");
	}
	BankAccount(int acno, String name)
	{
		this(acno,name,800.00);
	}
	BankAccount(int acno,String name,double bal)
	{
		this.acno=acno;
		this.name=name;
		this.bal=bal;
	}
	void display()
	{
		System.out.println(acno+" "+name+" "+bal);
	}
}
