package StringPrograms;

import java.util.Scanner;

public class ReverseString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	String s="Welcome to java";
		String[] word=s.split("");
		String revword=" ";
		for(int i=word.length-1;i>=0;i--)
		{
			revword+=word[i]+"";
		}
		System.out.println(revword);
		
	/*
	Reverse string
	
	    String[] words=s.split(" ");
	    String revstring="";
	    for(String w:words)
	    {
	    	String revword="";
	    for(int i=w.length()-1;i>=0;i--)
	    {
	    	revword=revword+w.charAt(i)+"";
	    	
	    }
	    revstring=revstring+revword+" ";
	    }
	    System.out.println(revstring);
	    
	     */
		
		/* input welcome to java output java to welcome 
		
		String s="welcome to java";
		String[] words=s.split(" ");
		String revstring="";
		for(int i=words.length-1;i>=0;i--)
		{
			revstring=revstring+words[i];
			if(i!=0)
			{
				revstring+=" ";
			}
		}
	System.out.println(revstring);
	*/
		/* input ""abc-2019"" output [abc] 
		                         [2019]
		 
		/*String s="abc-2019";
		String[] words=s.split("-");
		for(String word:words)
		{
			System.out.println("["+word+"]");
		}*/
}
}