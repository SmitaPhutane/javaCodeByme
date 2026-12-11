package Day2;

public class SmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int n1=10,n2=2,n3=3;
		
		if(n1<n2 && n1<n3)
		{
			System.out.println("smallest number is "+n1);
		}
		else if(n2<n1 && n2<n3)
		{
			System.out.println("smallest number is "+n2);
		}
		else
		{
			System.out.println("smallest number is "+n3);
		}

	}

}
