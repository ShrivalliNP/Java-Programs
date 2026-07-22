
public class FirstNonRepeatingCharacter {

	 public static void main(String[] args) {

	        String a = "aaabacbcddee";
	        boolean found = true;

	        for (int i = 0; i < a.length(); i++) {
	            boolean flag = true;

	            for (int j = 0; j < a.length(); j++) {
	                if (i != j && a.charAt(i) == a.charAt(j)) {
	                    flag = false;
	                    break;
	                }
	            }

	            if (flag) {
	                System.out.println("Non-repeating character: " + a.charAt(i));
	                found = false;
	                break;
	            }
	        }
	            if (found) {
		            System.out.println("Not found");
		        }
	        }

	        
	    }


