
public class MissingNumberInAnArray {

	public static void main(String[] args) {
		int arr[]= {1,2,3,5};
		int n=arr.length+1;
		int sum=0;
		int total=n*(n+1)/2;
		for(int num:arr)
		{
			sum=sum+num;
		}
		System.out.println("Missing number is :"+(total-sum));
	}

}
