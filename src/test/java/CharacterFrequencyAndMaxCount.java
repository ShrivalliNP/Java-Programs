import java.util.HashMap;
import java.util.Scanner;
 
public class CharacterFrequencyAndMaxCount {
	public static void getMaxFreq(String str)
	{
		HashMap<Character,Integer> map=new HashMap<>();
		int count=0;
		char ans=' ';
		for(int i=0;i<str.length();i++)
		{
			char ch=str.charAt(i);
			if(!String.valueOf(ch).isBlank())
			{
				map.put(ch,map.getOrDefault(ch, 0)+1);
				if(count<map.get(ch))
				{
					count=map.get(ch);
					ans=ch;
				}
			}
		}
		System.out.println("Character frequency"+map);
		System.out.println("Maximum occuring frequency "+ans+" occured "+count+" times");
	}
public static void main(String[] args)
{
	Scanner sc=new Scanner(System.in);
	System.out.println("Enter a String");
	String input=sc.nextLine();
	getMaxFreq(input);
	 sc.close();
}
}
 
 