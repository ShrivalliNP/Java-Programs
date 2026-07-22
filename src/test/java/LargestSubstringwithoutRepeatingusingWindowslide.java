import java.util.HashSet;

public class LargestSubstringwithoutRepeatingusingWindowslide {

	public static void main(String[] args) {
	String s="abcabcabd";
	String result=longestSubstring(s);
	System.out.println("Longest substring is:"+result+" "+result.length());		
	}

public static String longestSubstring(String s)
{
	int left=0,right=0;
	int maxlength=0;
	int startIndex=0;
	HashSet<Character> seen=new HashSet<>();
	
	while(right<s.length())
	{
		
		char currch=s.charAt(right);
		//if character is already present move the left pointer to remove duplicates
	while(seen.contains(currch))
	{
		seen.remove(s.charAt(left));
		left++;
	}
	//add current character and expand the window
	seen.add(currch);
	//update the max length and starting index
	if(right-left+1>maxlength)
	{
		maxlength=right-left+1;
		startIndex=left;
	}
	right++;
}
//return substring
	return s.substring(startIndex,startIndex+maxlength);
}
}