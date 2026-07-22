
public class TwoArraysAreEqual {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[] = { 1, 2, 3, 5};
		int b[] = { 1, 2, 3, 4};
		boolean flag = true;
		if (a.length == b.length) {
			for (int i = 0; i < a.length; i++) {
					if (a[i] != b[i]) {
						flag = false;
						break;

				}
			}
		}
			
		
		if (!flag) {
			System.out.println("Arrays are not equal");
		} else
			System.out.println("Arrays are equal");

	}

}
