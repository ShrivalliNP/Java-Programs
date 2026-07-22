package StringPrograms;

public class Reverseindividualword {

	public static void main(String[] args) {
		String s="Welcome to java";
		String[] words=s.split(" ");
		String rev_string="";
		for(String w:words)
		{
			String revword="";
			for(int i=w.length()-1;i>=0;i--) {
				revword=revword+w.charAt(i);
			}
			rev_string=rev_string+revword+" ";
		}
  System.out.println(rev_string);
	}

}
