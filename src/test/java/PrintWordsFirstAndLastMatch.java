
public class PrintWordsFirstAndLastMatch {

	public static void main(String[] args) {
		String s[]= {"madam","radar","java"};
		int size=s.length;
		System.out.println("words which match their first and last letters are");
		for(String w:s)
		{
			w=w.replaceAll("[^a-zA-Z]", "");
			if(w.length()>1)
			{
				char first=w.charAt(0);
				char last=w.charAt(w.length()-1);
				if(first==last)
				{
					System.out.println(w);
				}
			}
		}
	}

}
