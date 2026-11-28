
public class MainPerfectNumber1 {
	public static void main(String[] args) {
		int num=5;
		int sum=0;
		
		for(int i=1;i<num;i++) {
			if(num%i==0) {
				sum+=i;
			}
		}
		if(sum==num) {
			System.out.println("Perfect Number");
		}else {
			System.out.println("Not Perfect Number");
		}
		
	}

}
