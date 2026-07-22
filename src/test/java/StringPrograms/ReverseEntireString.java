package StringPrograms;

public class ReverseEntireString {

	public static void main(String[] args) {
		String s="welcome to java";
		String[] words=s.split(" ");
		String rev_string="";
		for(int i=words.length-1;i>=0;i--)
		{
			rev_string=rev_string+words[i]+" ";
		}
System.out.println(rev_string);
	}

}
