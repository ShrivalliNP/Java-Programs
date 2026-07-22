
public class Main {
	public static void main(String[] args) {
		String str = "Java";

		char[] charArray = str.toCharArray();

		// Print array elements
		for (char c : charArray) {
			System.out.println(c);
		}
	}}

A.toCharArray()Output:
code
Text
J
a
v
a Why/When to use:Use this
when youneed to perform character- level manipulation.
Strings in Java are immutable (cannot be changed), so if you need to swap letters, sort the characters, or check every individual
character (like counting vowels), converting to a char[] is the standard way.

B. String to String[](Array of Words/Parts)
	Use the split() method with a delimiter (like a space or comma).
code Java
public class Main {
    public static void main(String[] args) {
        String str = "Apple,Banana,Orange";
        
        // Split by comma
        String[] fruitArray = str.split(",");
        
        System.out.println(fruitArray[1]); // Output: Banana
    }
}

B. split()
Output:
code
Text
Banana
Why/When to use: Use this when your string contains structured data separated by a specific character (delimiter) like a comma, space, or hyphen.
Common Scenario: Parsing a CSV file line ("John,Doe,30") or breaking a sentence into individual words to count them.

2. Array to String
Converting an array back to a String depends on whether you want a readable format (for debugging) or a combined single string (for logic).
A. char[] to String
You can pass the character array directly into the String constructor.
code
Java
public class Main {
    public static void main(String[] args) {
        char[] charArray = {'H', 'e', 'l', 'l', 'o'};
        
        String str = new String(charArray);
        
        System.out.println(str); // Output: Hello
    }
}

B. split()
Output:
code
Text
Banana
Why/When to use: Use this when your string contains structured data separated by a specific character (delimiter) like a comma, space, or hyphen.
Common Scenario: Parsing a CSV file line ("John,Doe,30") or breaking a sentence into individual words to count them.
B. String[] to a Single String (Joining)
If you have an array of words and want to join them with a delimiter, use String.join().
code
Java
public class Main {
    public static void main(String[] args) {
        String[] words = {"I", "love", "Java"};
        
        // Join with spaces
        String joinedStr = String.join(" ", words);
        
        System.out.println(joinedStr); // Output: I love Java
    }
}
C. Any Array

to String (For Printing/Debugging)
If you want to quickly see the contents of an array (including int[] or double[]), use Arrays.toString().
code
Java

import java.util.Arrays;

public class Main {
	public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        String[] fruits = {"Apple", "Banana"};

        System.out.println(Arrays.toString(numbers)); // Output: [1, 2, 3, 4, 5]
        System.out.println(Arrays.toString(fruits));  // Output: [Apple, Banana]
    }
}

Summary Table
Direction	Method
Use Case String→
char[]	str.toCharArray()
To manipulate
individual characters.String→
String[]	str.split(",")To break
a sentence
into words.char[]→String new String(charArray)
To turn
characters back
into a word.String[]→
String	String.join(" ",array)
To combine
words into
a sentence.Array→
String	Arrays.toString(array)
For debugging/
printing the


chevron_right
Here are
the outputs for
the programs
provided previously, along
with a
detailed explanation
of why
and when
to use
each approach.1.
String to
Array

B. split()
Output:
code
Text
Banana
Why/When to use: Use this when your string contains structured data separated by a specific character (delimiter) like a comma, space, or hyphen.
Common Scenario: Parsing a CSV file line ("John,Doe,30") or breaking a sentence into individual words to count them.
2. Array to String
A. new String(charArray)
Output:
code
Text
Hello
Why/When to use: This is the direct inverse of toCharArray(). Once you have finished modifying characters in an array (e.g., you reversed them or encrypted them), you use this to turn them back into a usable String object for your application's UI or database.
B. String.join()
Output:
code
Text
I love Java
Why/When to use: Use this when you have a list or array of words and you want to combine them into a single sentence or path with a separator.
Common Scenario: Converting a list of tags ["Java", "Coding", "Help"] into a single string "Java, Coding, Help" to display on a website.
C. Arrays.toString()
Output:
code
Text
[1, 2, 3, 4, 5]
[Apple, Banana]
Why/When to use: This is primarily for Debugging and Logging.
The Trap: If you try to print an array directly using System.out.println(myArray), Java prints a memory address (e.g., [I@15db9742). Arrays.toString() converts the content into a human-readable format so you can see what is actually inside the array during development.
Summary Table: Why and When
Method	Best Used For...	Why?
toCharArray()	Algorithms	To sort or change individual letters.
split()	Data Parsing	To extract specific values from a formatted string.
new String()	Finalizing	To convert a char-buffer back to text after processing.
String.join()	Formatting	To create a readable string from multiple words.
Arrays.toString()	Troubleshooting	To see the contents of an array in the console/log