
public class LArgestandSmallestOfArrays {

	public static void main(String[] args) {
		int num[]= {20,10,25,60,75,15,80,50};
		int min=num[0];
		int max=num[0];
		for(int i=0;i<num.length;i++)
		{
			if(num[i]<min)
			{
				min=num[i];
			}
		if(num[i]>max)
		{
			max=num[i];
		}
		
		}
		System.out.println("minimum of array is :"+min);
		System.out.println("maximum of array is :"+max);

	}

}
