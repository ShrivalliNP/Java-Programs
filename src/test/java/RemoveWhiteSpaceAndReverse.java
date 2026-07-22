
public class RemoveWhiteSpaceAndReverse {

	public static void main(String[] args) {
		String str = "Hello world Java";
		String s = "";
		String ns = str.replaceAll("\\s+","");
		for (int i =ns.length()-1;i >= 0; i--) {
			s = s + ns.charAt(i);
		}
		System.out.println(s);
	}

}
