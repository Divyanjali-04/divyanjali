class Test  
{
	public static void main(String[] args) 
	{
		String str="racar";
		
		//reading reverse 
		String rev="";
		
		for(int i=str.length()-1;i>=0;i--)
		{
			char ch=str.charAt(i);
			
			rev += ch;
		}
		
		if(str.equals(rev))
			System.out.println("It is a palindrome string");
		else
			System.out.println("It is not a palindrome string");
	}
}

