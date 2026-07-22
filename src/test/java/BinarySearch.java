import java.util.Arrays;

public class BinarySearch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
int a[]= {1,2,3,4,5,6,7,8,9,10,11};
/*int key=12;
int l=0;
int h=a.length-1;
boolean status=false;
while(l<=h)
{
	int m=(l+h)/2;
	if(a[m]==key) {
		System.out.println("key found "+a[m]);
		status=true;
		break;
	}
	if(a[m]<key)
	{
		l=m+1;
	}
	if(a[m]>key) {
		h=m-1;
	}
}
if(status==false)
{
	System.out.println("Key not found");
}
*/
System.out.println(Arrays.binarySearch(a, 12));
	}

}
