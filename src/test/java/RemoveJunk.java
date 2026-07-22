
public class RemoveJunk {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "@4435hajahsAGDSH@(*&#(@*$))";
		String s = str.replaceAll("[^a-zA-Z0-9]", "");
		System.out.println(s);

	}

}
