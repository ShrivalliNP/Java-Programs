import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;

public class dooggninrom {

	public static void main(String[] args) {
	String s="Java Programming";
	String[] st=s.split(" ");
	String rev="";
	for(String indword:st)
	{
		String revword="";
		if(indword.equals("Java"))
		{
			rev=rev+indword;
		}
		else {
			for(int i=indword.length()-1;i>=0;i--)
			{
				revword=revword+indword.charAt(i);			}
		}
		rev=rev+revword+" ";
	}
	System.out.println(rev);
	}
}

