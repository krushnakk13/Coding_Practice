
public class ReverseVowles {
	public static void main(String[] args) {
		String str= "payment";
		char[]ch=str.toCharArray();
		
		int i=0 , j=ch.length-1;
		
		while(i<j) {
			if("aeiouAEIOU".indexOf(ch[i]) == -1) {
				i++;
			}else if("aeiouAEIOU".indexOf(ch[j]) == -1) {
				j--;
			}else {
				char temp= ch[i];
				ch[i] = ch[j];
				ch[j] = temp;
				
				i++;
				j--;
			}
		}
		
		System.out.println(new String(ch));
	}

}
