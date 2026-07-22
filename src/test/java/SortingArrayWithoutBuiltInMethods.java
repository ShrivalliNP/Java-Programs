import java.util.Arrays;

public class SortingArrayWithoutBuiltInMethods {

	public static void main(String[] args) {
int arr[]= {4,50,1,899,94};
for(int i=0;i<arr.length-1;i++)
{
	for(int j=i+1;j<arr.length;j++)
	{
		if(arr[i]>arr[j])
		{
			int temp=arr[i];
			arr[i]=arr[j];
			arr[j]=temp;
		}
	}
}
System.out.println("Sorted array is: "+Arrays.toString(arr));
		
}

	}


