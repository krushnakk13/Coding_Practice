
public class MainMissingNumber {
	public static void main(String[] args) {
		int []arr= {1,2,3,5,6,7};
		int n=7;
		
		int sum=n*(n+1)/2;
		int arrSum=0;
		
		for(int num:arr) {
			arrSum+=num;
		}
		
		System.out.println("Missing Number Is: "+(sum-arrSum));
	}

}
