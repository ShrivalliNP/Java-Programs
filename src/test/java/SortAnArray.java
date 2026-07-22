import java.util.Arrays;

public class SortAnArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {3,3,6,13,4,5,20};
int size=a.length;
for(int i=0;i<size;i++)
{
	for(int j=i+1;j<size;j++)
	{
		if(a[i]>a[j])
		{
			int temp=a[i];
			a[i]=a[j];
			a[j]=temp;
		}
	}
	
}
System.out.println(a[size-2]);

	}

}
