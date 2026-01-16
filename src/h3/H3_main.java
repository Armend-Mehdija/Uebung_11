package h3;

public class H3_main {
	public static void main(String[] args) {
		int[] array = {12, 11, 13, 5, 6, 7, 1, 2, 3, 100, 42, 17};
		System.out.println("unsortiert: ");
		printArray(array);
		
		int[] sortedArray = mergeSort(array);
		System.out.println("sotiert: ");
		printArray(sortedArray);
	}
	public static int[] mergeSort(int[]array) {
		if(array.length <= 1) {
			return array;
		}
		int middle = array.length / 2;
		int[] left = new int[middle];
		int[] right = new int[array.length-middle];
		System.arraycopy(array, 0, left, 0, middle);
		System.arraycopy(array, middle, right, 0, array.length - middle);
		right = mergeSort(right);
		left = mergeSort(left);
		return merge(left, right);
	}
	
	public static int[] merge(int[] left, int[] right) {
		int[]result = new int[left.length + right.length];
		int a = 0, b = 0, c = 0;
		while(a < left.length && b < right.length) {
			if(left[a] <= right[b]) {
				result[c++] = right[b++];
			} else {
				result[c++] = right[b++];
			}
		}
		while(a < left.length) {
			result[c++] = left[a++];
		}
		while(b < right.length) {
			result[c++] = right[b++];
		}
		return result;
	}
	public static void printArray(int[]array) {
		for (int num : array) {
			System.out.println(num + "");
		}
		System.out.println();
	}
}
