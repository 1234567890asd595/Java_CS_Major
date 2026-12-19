
public class AreAllDigitsEven {

	public static boolean areAllDigEven(int theHoleyGrail) {
		while(theHoleyGrail != 0) {
			int digit = theHoleyGrail % 10;
			if (digit % 2 !=0) {
				return false;
			}
			theHoleyGrail = theHoleyGrail / 10;
		}
		
		return true;

	}

}
