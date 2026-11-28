
public class MissingNumberProgram {
	public static void main(String[] args) {
		int[]arr= {1,2,3,4,6,7};
		int n=7;
		
		int sum=n*(n+1)/2;
		int arrSum=0;
		
		for(int num:arr) {
			arrSum+=num;
		}
		
		System.out.println("Missing Number is : "+(sum-arrSum));
	}

}
