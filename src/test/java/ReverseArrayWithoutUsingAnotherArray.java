import java.util.Arrays;

public class ReverseArrayWithoutUsingAnotherArray {

	public static void main(String[] args) {
		int num[]= {10,20,30,40,50};
		int left=0,right=num.length-1;
		while(left<right)
		{
			int temp=num[left];
			num[left]=num[right];
			num[right]=temp;
			left++;
			right--;
			
			
		}
		//Arrays.toString is a method provided by java.util.Arrays class since we can't display arrsys using (System.out.println(num)):, so 
		//we use Arrays.toString method,it takes array as an input and returns a string representation of it's contents,to print it in readable format
		System.out.println("reversed array is: "+Arrays.toString(num));

	}

}
