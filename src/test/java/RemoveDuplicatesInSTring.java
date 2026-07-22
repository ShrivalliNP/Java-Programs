import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicatesInSTring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String s = "Programming";
		String result = removeDuplicates(s);
		System.out.println(result);

	}

	public static String removeDuplicates(String str) {
		Set<Character> seen = new LinkedHashSet<>();
		StringBuilder sb = new StringBuilder();
		for (char ch : str.toCharArray()) {
			if (!seen.contains(ch)) {
				seen.add(ch);
				sb.append(ch);
			}
		}
		return sb.toString();

	}
}
