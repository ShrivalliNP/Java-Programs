package StringPrograms;

public class VowelsInaString {

	public static void main(String[] args) {
		String s="welcome to java";
		String newstring=s.toUpperCase();
         int vowel=0;
         int consonants=0;
         int space=0;
         for(int i=0;i<s.length();i++)
        	 {
        	 char ch=s.charAt(i);
        	 if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u')
        	 {
        		 vowel++;
        	 }
        	
        	 else
        	 {
        	 consonants++;
        	 }
        
        	 }
         System.out.println("Number of vowels:"+vowel);
         System.out.println("Number of consonants:"+consonants);
	}
}
