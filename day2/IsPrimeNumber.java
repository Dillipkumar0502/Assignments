package week1.day2;

public class IsPrimeNumber {

	public static void main(String[] args) {
		int i;
		int n=3; // n is the input
		for (i =2;i<n-1;i++) //Divides the n value from 2 to n-1
		{
			if (n%i!=0)
			{
				continue;
			}
			else {System.out.println("It is not a Prime Number");
			break;
			}
			}
		if (i== n-1) {
			System.out.println("It is a Prime Number");
			
		
	}

}
}