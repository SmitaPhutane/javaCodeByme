package Day4;

public class PalindromNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int input=559;
		int revers=0;
		int temp=input;
		
  		while(input != 0) 
			{
		   
			revers=revers*10 + input % 10;
			input= input / 10;
			
			}
		System.out.println("reverse number is "+revers);
 
		if(temp == revers)
		{
			System.out.println("number is palindrom");
		}else
		{
			System.out.println("number is not palindrom");
		}
	
		
	}

}
