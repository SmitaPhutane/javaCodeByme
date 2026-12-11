package Day4;

public class EvenAndOddCount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int num=12463579;
		int onum=num;
		int evncount=0,oddcount=0;
		
		while(num!=0)
		{
			int temp=num % 10; //Extract the last digit
		
			if(temp%2 == 0) 
		{
		    evncount++;
		}
		else
		{
			oddcount++;
		}
			num=num/10; //Remove the last digit
		}
		System.out.println("original number is "+onum);
		System.out.println("even number count is "+evncount);
		System.out.println("odd number count is "+oddcount);

	}}


