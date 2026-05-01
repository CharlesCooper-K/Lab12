
public class Lab12Prob01 {
	public static void main(String[] args) {
		
	}


public static String reverseString(String chara) {
	if (chara.length() <= 1) {
		return chara;
	}
	
	return chara.charAt(chara.length() - 1) + chara.substring(0, chara.length() - 1);
}
}
