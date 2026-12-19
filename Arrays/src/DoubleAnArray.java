
public class DoubleAnArray {
	public static void main(String[] args) {
		int[] myArr = {4,1,1,1,4};
		int[] newArr = copyArrayX_Times(myArr, 5);
		for (int i = 0; i < newArr.length; i++) {
			System.out.print(newArr[i] + " ");
		}
	}
	public static int[] copyArrayX_Times(int[] original, int copies) {
		int[] newArr = new int[original.length*copies];
		for (int i = 0; i < newArr.length; i += original.length) {
			for (int j = 0; j < original.length; j++) {
				newArr[j+i] = original[j];
			}
		}
		return newArr;
	}
}
