import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;

public class RemoveDuplicatesInStringArray {

	public static void main(String[] args) {
		String[] str= {"a","java","a"};
		
	HashSet<String> set=new LinkedHashSet<>(Arrays.asList(str));
	String result=String.join(",", set);
	System.out.println(result);
		
	}

}
