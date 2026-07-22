import java.util.HashSet;

public class DuplicatesInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String arr[] = {  "java", "python" ,"c","c++","c"};
/*boolean status=false;
for(int i=0;i<arr.length;i++)
{
	for(int j=i+1;j<arr.length;j++)
	{
		if(arr[i].equals(arr[j]))
		{
			status=true;
			System.out.println("Duplicate found:"+arr[i]);
		}
	}
}
if(status==false)
{
	System.out.println("Duplicate not found");
}
		*/
		//Approach2
		HashSet <String> langs=new HashSet();
		boolean status=false;
		for(String l:arr)
		{
			if(!langs.add(l))
			{
				System.out.println("Found duplicate"+" "+l);
				status=true;
			}
		}
		if(status==false)
		{
			System.out.println("Duplicate not found");
		}
	}

}
