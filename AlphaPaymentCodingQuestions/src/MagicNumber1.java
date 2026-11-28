
public class MagicNumber1 {
	public static void main(String[]args) {
		
		int num=1729;
		int sum=0;
		
		while(num>0) {
			sum=sum+num%10;
			num = num/10;
		}
		
		int finalSum=0;
		
		if(sum>9) {
			
			finalSum = finalSum+sum%10;
			sum= sum/10;
		}
		
		if(finalSum==1 || finalSum ==10 ) {
			System.out.println("Magic Number");
		}else {
			System.out.println("Not Magic Number");
		}
	}

}
