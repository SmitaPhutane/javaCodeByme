package Day2;

public class SmallestNumUsingTernaryOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*max = (n1 > n2) ? 
          (n1 > n3 ? n1 : n3) : 
          (n2 > n3 ? n2 : n3);*/
		
		int n1=1,n2=2,n3=3,small;
		
		/*small=(n1<n2) ? (n1<n3 ? n1 : n3):(n2<n3 ?n2:n3);
		{System.out.println(small);}*/
		small=(n1<n2 && n1<n3)? n1: (n2<n1 && n2<n3)? n2:n3;
		System.out.println(small);
		

	}

}
