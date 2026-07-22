import java.util.HashMap;

public class Freq {

	public static void main(String[] args) {
	String s="Welcome Welcome cz";
	String str[]=s.split(" ");
	String finalWord=" ";
	for(String w:str)
	{
		String rev=" ";
		for(int i=w.length()-1;i>=0;i--)
		{
			rev=rev+w.charAt(i);
		}
		finalWord=finalWord+rev+" ";
	}
	System.out.println(finalWord);
	}

}
