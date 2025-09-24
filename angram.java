import java.util.Arrays;
class Test  
{
	public static void main(String[] args) 
	{
		String str1 ="silent"; 
		String str2 ="listen"; 
		
		char[] carr1 = str1.toCharArray();
		char[] carr2 = str2.toCharArray();
		
		Arrays.sort(carr1); // e i l n s t 
		Arrays.sort(carr2); // e i l n s t 
		
		if(carr1.length != carr2.length)
		{
			System.out.println("It is not a anagram string");
			System.exit(0);
		}
		else
		{
			boolean flag=true;
			for(int i=0;i<carr1.length && i<carr2.length;i++)
			{
				if(carr1[i]!=carr2[i])
				{
					flag=false;
					break;
				}
			}
			
			if(flag==true)
				System.out.println("It is a anagram string");
			else
				System.out.println("It is not a anagram string");
		}
	}
}

