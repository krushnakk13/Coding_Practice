
public class MainMultiplicationTableWithoutLoop1 {
	public static void main(String[] args) {
		int num=5;
		
		printTable(5,1);
	}
	static void printTable(int num,int i) {
		if(i>10) {
			return;
		}
		
		System.out.println(num+"*"+i+"="+(num*i));
		printTable(num,i+1);
	}
	

}
