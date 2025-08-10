package week1.day2;

public class FibonacciSeries {

	public static void main(String[] args) {
		//Initializing the variables as below
		
				int a= -1;
				int b=1;
				int c;
				System.out.println("Fibonacci Series:");
				// Continue the loop till the number of  counts
				for (int count=0; count < 9; count++) {
					
					c=a+b;
					System.out.println(+c);
					a=b;
					b=c;	
					
					
				}
					
				

			}

		}