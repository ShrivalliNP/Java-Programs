import java.util.*;
public class FinDDuplicatCharInString {

	public static void main(String[] args) {
		
		   
		        // We already have the array
		        String str="Java Programming";
		        str=str.toLowerCase();
		        str=str.replaceAll("\\s","");
		       Map<Character,Integer> map=new HashMap<>();
		       
		        for(char c:str.toCharArray())
		        {
		            if(Character.isLetterOrDigit(c))
		            {
		                map.put(c,map.getOrDefault(c,0)+1);
		            }
		        }
		       System.out.println("Duplicate charcaters:");
		       for(Map.Entry<Character,Integer> entry:map.entrySet())
		       {
		           if(entry.getValue()>1){
		               System.out.println(entry.getKey()+"->"+entry.getValue());
		           }
		           }
		        
		    }
		}

	
