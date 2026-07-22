package StringPrograms;

public class abcstringarray {

	public static void main(String[] args) {
		String s="abc-2019";
		String[] w=s.split("-");
		for(String words:w)
		{
			System.out.println("["+words+"]");
		}

	}

}
