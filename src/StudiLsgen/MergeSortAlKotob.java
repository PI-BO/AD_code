package StudiLsgen;

import java.util.Arrays;

public class MergeSortAlKotob {

	public static void main(String[] args) {

		int[] a = { 99, 0, 33, 27, 87, 80, 65, 77, 39, 88 };

		System.out.println("Zu sortierendes Array: " + Arrays.toString(Arrays.copyOfRange(a, 0, a.length)));
		mergeSort(a, 0, a.length - 1);
		System.out.println("Sortiertes Array: ");
		for (int i = 0; i < a.length; i++) {
			System.out.print(a[i] + " ");
		}
	}

	public static void mergeSort(int[] inputArray, int left, int right) {
		int inputLength = inputArray.length;

		if (inputLength < 2) {
			return;
		}
		int midIndex = (right + left) / 2;
		int[] leftHalf = new int[midIndex];
		int[] rightHalf = new int[inputLength - midIndex];

		for (int i = 0; i < midIndex; i++) {
			leftHalf[i] = inputArray[i];
		}
		for (int i = midIndex; i < inputLength; i++) {
			rightHalf[i - midIndex] = inputArray[i];
		}

		mergeSort(leftHalf, left, midIndex);

		mergeSort(rightHalf, left, inputLength);
		System.out.println("Aufruf von sortiereMitMergeSort mit begin= " + left + " und End=" + right);

		System.out.println("Zu sortierender  Array" + Arrays.toString(Arrays.copyOfRange(inputArray, left, right)));

		sortiere(inputArray, leftHalf, rightHalf);
		System.out.println("Gemergender Array" + Arrays.toString(Arrays.copyOfRange(inputArray, 0, inputArray.length)));

	}

	private static void sortiere(int[] inputArray, int[] leftHalf, int[] rightHalf) {
		int leftSize = leftHalf.length;
		int rightSize = rightHalf.length;
		int i = 0;
		int j = 0;
		int k = 0;

		while (i < leftSize && j < rightSize) {
			if (leftHalf[i] > rightHalf[j]) {
				inputArray[k] = leftHalf[i];
				i++;
			} else {
				inputArray[k] = rightHalf[j];
				j++;
			}
			k++;
		}
		while (i < leftSize) {
			inputArray[k] = leftHalf[i];
			i++;
			k++;
		}
		while (j < rightSize) {
			inputArray[k] = rightHalf[j];
			j++;
			k++;
		}

	}

}
