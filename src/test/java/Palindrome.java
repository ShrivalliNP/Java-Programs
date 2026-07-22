
public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int i = 453;
		int rev = 0;
		int rem = 0;

		while (i > 0) {
			rem = i % 10;
			rev = rev * 10 + rem;
			i=i/10;
		}
		System.out.println(rev);
	}

}
