
public class MultiplicationTable1 {
	public static void main(String[] args) {
		int n=5;
		printTable(5,1);
	}
	
	static void printTable(int n,int i) {
		if(i>10) {
			return;
		}
		System.out.println(n +" X " + i +" = " + (n*i));
		printTable(n,i+1);
	}

}
