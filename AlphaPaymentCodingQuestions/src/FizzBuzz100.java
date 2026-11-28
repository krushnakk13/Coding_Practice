
public class FizzBuzz100 {
	public static void main(String[]args) {
		
		int n=1000;
		
		for(int i=1;i<=n;i++) {
			if(i%3==0 && i%5==0 && i%7==0) {
				System.out.println("Fizz Buzz Pop");
			}else if(i%3==0) {
				System.out.println("Fizz");
			}else if(i%5==0) {
				System.out.println("Buzz");
			}else if(i%7==0) {
				System.out.println("Pop");
			}else {
				System.out.println(i);
			}
		}
	}

}
