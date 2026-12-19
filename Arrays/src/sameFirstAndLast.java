
public class sameFirstAndLast {
	public static String[] sameFAndL(String[] strArr) {
		int resultLen = 0;
		for (int i = 0; i < strArr.length; i++) {
			if(strArr[i].charAt(0) == strArr[i].charAt(strArr[i].length()-1)) {
				resultLen++;
			}
		}
		
		String[] resultArr = new String[resultLen];
		for (int i = 0; i < resultArr.length; i++) {
			if(strArr[i].charAt(0) == strArr[i].charAt(strArr[i].length()-1)) {
				resultArr[i] = strArr[i];
			}
		
		}
		
		return resultArr;
	}
}
