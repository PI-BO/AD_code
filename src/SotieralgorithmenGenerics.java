import java.util.Arrays;

public class SotieralgorithmenGenerics<T extends Comparable<T>> {

	static boolean verbose = false;

	private static enum sort_algorithm {
		BUBBLESORT, INSERTIONSORT, SELECTIONSORT,
		MERGESORT, THREEWAYMERGESORT,
		QUICKSORT, QUICKSORT_AUS_BESCHREIBUNG, QUICKSORT_AUS_VORLESUNG,
		COUNTINGSORTINSTABIL, COUNTINGSORT,
		RADIXSORT, RADIXSORTINLINE,
		BUCKETSORT
	}

	public void bubbleSort(T[] a) {
		boolean swapped = false; // Vermerkt ob Vertauschung im Durchlauf
		int j = 0;
		do { // Beginn des Durchlaufes
			swapped = false;
			for (int i = 0; i < a.length - 1 - j; i++) {
				if (a[i].compareTo(a[i + 1]) < 0) { // Vergleiche Elemente
					swap(a, i, i + 1); // Vertausche ggfs. Elemente
					swapped = true; // Vermerkt:(mind. 1) Vertauschung passiert
				}
			}
			j++;
		} while (swapped); // Ende des Durchlaufes
	}

	public void bubbleSortFor(T[] a) {
		for (int i = 0; i < a.length - 1; i++) {
			for (int j = 0; j < a.length - 1 - i; j++) {
				if (a[j].compareTo(a[j + 1]) > 0) { // Vergleiche Elemente
					swap(a, j, j + 1); // Vertausche ggfs. Elemente
				}
			}
		}
	}

	// public <T extends Comparable<T> > void bubbleSort(T[] a) {
	// boolean swapped = false; // Vermerkt ob Vertauschung im Durchlauf
	// do { // Beginn des Durchlaufes
	// swapped = false;
	// for(int i = 0; i < a.length - 1; i++) {
	// if (a[i].compareTo(a[i+1]) > 0) { // Vergleiche Elemente
	// swap(a, i, i+1); // Vertausche ggfs. Elemente
	// swapped = true; // Vermerkt:(mind. 1) Vertauschung passiert
	// }
	// } while (swapped); // Ende des Durchlaufes
	// }

	public void insertionSort(T[] a) {
		for (int i = 1; i < a.length; i++) {
			T toInsert = a[i]; // einzufügender Wert a[i] merken
			int decreasingIndex = i - 1; // Suche nach insertion point rueckwaerts.
			while ((decreasingIndex >= 0) && (toInsert.compareTo(a[decreasingIndex]) < 0)) {
				a[decreasingIndex + 1] = a[decreasingIndex];// eins nach rechts schieben
				decreasingIndex--;// dann decreasingIndex eins nach links "schieben".
			}
			a[decreasingIndex + 1] = toInsert;
		}
	}

	public void selectionSort(T[] a) {
		for (int i = 0; i < a.length - 1; i++) { // Durchlaufe Array
			int minElementIndex = i;
			for (int j = i + 1; j < a.length; j++) { // Durchlaufe unsortierten Teil des Arrays
				if (a[j].compareTo(a[minElementIndex]) < 0) {// Falls kleinstes gefunden
					minElementIndex = j; // …Merken!
				}
			}
			swap(a, i, minElementIndex); // Tausche kleinstes aus unsortiertem Teil-Arrays an den Anfange des
											// Teil-Arrays
		}
	}

	public void mergeSort(T[] a) {

		T[] helpa = Arrays.copyOf(a, a.length);
		doMergeSort(a, 0, a.length - 1, helpa);
	}

	public void doMergeSort(T[] a, int left, int right, T[] helpa) {
		if (right - left > 0) {
			int middle = (left + right) / 2;
			doMergeSort(a, left, middle, helpa); // Sortiere a[left,…,middle]
			doMergeSort(a, middle + 1, right, helpa); // Sortiere a[middle+1,…,right]
			mergeParts(a, left, middle, right, helpa); // Füge die 2 Teile zusammen
		}
	}

	public void sortiereMitQuicksort(T[] a, int min,
			int max) {
		if (verbose)
			System.out.println("Aufruf von sortiereMitQuicksort "
					+ "min = " + min + " und max = " + max + ".");
		if (max - min <= 0) {
			if (verbose)
				System.out.println("Array ist sortiert.");
		} else {
			int li = min;
			int re = max;
			int m = (min + max) / 2;
			if (verbose)
				System.out.println("Der mittlere Index ist " + m + ".");

			while (li <= re) {
				while (a[li].compareTo(a[m]) < 0) {
					li++;
				}
				while (a[re].compareTo(a[m]) > 0) {
					re--;
				}
				if (li <= re) {
					T hilfe = a[li];
					a[li] = a[re];
					a[re] = hilfe;
					li++;
					re--;
				}
			}
			sortiereMitQuicksort(a, min, re);
			sortiereMitQuicksort(a, li, max);
		}
	}

	public void sortiereMitQuicksortAusBeschreibung(T[] a, int begin,
			int end) {
		if (verbose)
			System.out.println("Aufruf von sortiereMitQuicksortAusBeschreibung: \n"
					+ "begin = " + begin + " und end = " + end + ".");
		if (end - begin <= 0) {
			if (verbose)
				System.out.println("(Teil-)Array ist sortiert.");
		} else {
			int li = begin;
			int re = end;
			int m = (begin + end) / 2;
			if (verbose)
				System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
			if (verbose)
				System.out.println("Der Index des Pivot-Elementes ist " + m + ". Pivot-Element ist " + a[m]);
			T pivot = a[m];
			while (a[li].compareTo(pivot) < 0) {
				li++;
			}
			while (a[re].compareTo(pivot) > 0) {
				re--;
			}
			if (li <= re) {
				T hilfe = a[li];
				a[li] = a[re];
				a[re] = hilfe;
				li++;
				re--;
			}
			if (verbose)
				System.out.println("partitionierter Teil ist nun: "
						+ Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));

			sortiereMitQuicksortAusBeschreibung(a, begin, re);
			sortiereMitQuicksortAusBeschreibung(a, li, end);
		}
	}

	public void sortiereMitQuickSortAusVorlesung(T[] a, int begin, int end) {
		if (verbose)
			System.out.println("Aufruf von sortiereMitQuickSortAusVorlesung: \n"
					+ "begin = " + begin + " und end = " + end + ".");

		if (end - begin > 0) {
			int pivotIndex = partitioniere(a, begin, end);
			sortiereMitQuickSortAusVorlesung(a, begin, pivotIndex - 1);
			sortiereMitQuickSortAusVorlesung(a, pivotIndex + 1, end);
		}
	}

	private int partitioniere(T[] a, int left, int right) {
		T pivotValue = choosePivot(a, left, right);

		if (verbose)
			System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
		if (verbose)
			System.out.println("left: " + left + " right:" + right + " pivotValue:" + pivotValue);

		int i = left - 1;
		for (int j = left; j < right; j++) {
			if (a[j].compareTo(pivotValue) <= 0) {
				i++;
				swap(a, i, j);
			}
		}
		swap(a, i + 1, right);
		if (verbose)
			System.out.println(
					"partitionierter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
		return i + 1;

	}

	private void swap(T[] a, int i, int j) {
		if (verbose)
			System.out.println("swap " + a[i] + " " + a[j]);
		T temp = a[j];
		a[j] = a[i];
		a[i] = temp;
	}

	private T choosePivot(T[] a, int left, int right) {
		return a[right];
	}

	public void sortiereMitMergeSort(T[] a, T[] helpA, int begin, int end) {

		if (end - begin > 0) {
			int middle = (begin + end) / 2;
			sortiereMitMergeSort(a, helpA, begin, middle);
			sortiereMitMergeSort(a, helpA, middle + 1, end);
			if (verbose)
				System.out.println(
						"Aufruf von sortiereMitMergeSort mit " + "begin = " + begin + " und end = " + end + ".");
			if (verbose)
				System.out.println("Zu mergender Teil ist: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
			mergeParts(a, begin, middle, end, helpA);
			if (verbose)
				System.out.println("left: " + begin + " end:" + end + " middle:" + middle);
			if (verbose)
				System.out.println("Gemergter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
		}

	}

	public void mergeParts(T[] a, int leftEnd, int middle, int rightEnd, T[] helpA) {
		for (int i = leftEnd; i <= rightEnd; i++) {
			helpA[i] = a[i];
		}
		int leftIndex = leftEnd;
		int rightIndex = middle + 1;
		int outIndex = leftEnd;
		while (leftIndex <= middle && rightIndex <= rightEnd) { // alternative: use for-loop
			if (helpA[leftIndex].compareTo(helpA[rightIndex]) < 0) {
				a[outIndex] = helpA[leftIndex];
				leftIndex++;
			} else {
				a[outIndex] = helpA[rightIndex];
				rightIndex++;
			}
			outIndex++;
		}
		while (leftIndex <= middle) { // Copy rest of first half, if needed
			a[outIndex] = helpA[leftIndex];
			outIndex++;
			leftIndex++;
		}
		while (rightIndex <= rightEnd) { // Copy rest of second half, if needed
			a[outIndex] = helpA[outIndex];
			outIndex++;
			rightIndex++;
		}
	}

	private void merge(T[] a, T[] helpA, int left, int middle, int right) {
		int leftPartIndex = left;
		int rightPartIndex = middle + 1;
		int mergedIndex = left;
		for (int j = left; j <= right; j++) {
			helpA[j] = a[j];
		}

		while (leftPartIndex <= middle && rightPartIndex <= right) {
			if (helpA[leftPartIndex].compareTo(helpA[rightPartIndex]) > 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else {
				a[mergedIndex] = helpA[rightPartIndex];
				rightPartIndex++;
			}
			mergedIndex++;
		}
		while (leftPartIndex <= middle) {
			a[mergedIndex] = helpA[leftPartIndex];
			leftPartIndex++;
			mergedIndex++;
		}
		while (rightPartIndex <= right) {
			a[mergedIndex] = helpA[rightPartIndex];
			rightPartIndex++;
			mergedIndex++;
		}

	}

	public void sortiereMit3WayMergeSort(T[] a, T[] helpA, int begin, int end) {

		if (end - begin > 0) {
			int leftMiddle = begin + (end - begin) / 3;
			int rightMiddle = begin + 2 * (end - begin) / 3;
			sortiereMit3WayMergeSort(a, helpA, begin, leftMiddle);
			sortiereMit3WayMergeSort(a, helpA, leftMiddle + 1, rightMiddle);
			sortiereMit3WayMergeSort(a, helpA, rightMiddle + 1, end);
			if (verbose)
				System.out.println("Aufruf von sortiereMit3WayMergeSort: \n"
						+ "begin = " + begin + " und end = " + end + ".");
			if (verbose)
				System.out.println(
						"Zu mergender Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
			if (verbose)
				System.out.println(
						"left: " + begin + " end:" + end + " leftMiddle:" + leftMiddle + " rightMiddle:" + rightMiddle);
			merge3way(a, helpA, begin, leftMiddle, rightMiddle, end);
			if (verbose)
				System.out.println("Gemergter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
		}
	}

	// private void merge3way(T[] a, T[] helpA, int left, int leftMiddle, int
	// rightMiddle, int right) {
	// int leftPartIndex = left;
	// int middlePartIndex = leftMiddle + 1;

	// int rightPartIndex = rightMiddle + 1;
	// int mergedIndex = left;
	// for (int j = left; j <= right; j++) {
	// helpA[j] = a[j];
	// }

	private void merge3way(T[] a, T[] helpA, int left, int leftMiddle, int rightMiddle,
			int right) {
		int leftPartIndex = left;
		int middlePartIndex = leftMiddle + 1;

		int rightPartIndex = rightMiddle + 1;
		int mergedIndex = left;
		for (int j = left; j <= right; j++) {
			helpA[j] = a[j];
		}

		while (leftPartIndex <= leftMiddle && middlePartIndex <= rightMiddle && rightPartIndex <= right) {
			if (helpA[leftPartIndex].compareTo(helpA[middlePartIndex]) < 0
					&& helpA[leftPartIndex].compareTo(helpA[rightPartIndex]) < 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else if (helpA[middlePartIndex].compareTo(helpA[rightPartIndex]) < 0) {
				a[mergedIndex] = helpA[middlePartIndex];
				middlePartIndex++;
			} else {
				a[mergedIndex] = helpA[rightPartIndex];
				rightPartIndex++;
			}
			mergedIndex++;
		}
		// Copy remaining elements from left part
		while (leftPartIndex <= leftMiddle && middlePartIndex <= rightMiddle) {
			if (helpA[leftPartIndex].compareTo(helpA[middlePartIndex]) < 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else {
				a[mergedIndex] = helpA[middlePartIndex];
				middlePartIndex++;
			}
			mergedIndex++;
		}
		// Copy remaining elements from right part
		while (leftPartIndex <= leftMiddle && rightPartIndex <= right) {
			if (helpA[leftPartIndex].compareTo(helpA[rightPartIndex]) < 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else {
				a[mergedIndex] = helpA[rightPartIndex];
				rightPartIndex++;
			}
			mergedIndex++;
		}
		// Copy remaining elements from middle part
		while (middlePartIndex <= rightMiddle && rightPartIndex <= right) {
			if (helpA[middlePartIndex].compareTo(helpA[rightPartIndex]) < 0) {
				a[mergedIndex] = helpA[middlePartIndex];
				middlePartIndex++;
			} else {
				a[mergedIndex] = helpA[rightPartIndex];
				rightPartIndex++;
			}
			mergedIndex++;
		}
		// Copy remaining elements from left part
		while (leftPartIndex <= leftMiddle) {
			a[mergedIndex] = helpA[leftPartIndex];
			leftPartIndex++;
			mergedIndex++;
		}
		// Copy remaining elements from middle part
		while (middlePartIndex <= rightMiddle) {
			a[mergedIndex] = helpA[middlePartIndex];
			middlePartIndex++;
			mergedIndex++;
		}
		// Copy remaining elements from right part
		while (rightPartIndex <= right) {
			a[mergedIndex] = helpA[rightPartIndex];
			rightPartIndex++;
			mergedIndex++;
		}

		while (leftPartIndex <= leftMiddle && middlePartIndex <= rightMiddle) {
			if (helpA[leftPartIndex].compareTo(helpA[middlePartIndex]) < 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else {
				a[mergedIndex] = helpA[middlePartIndex];
				middlePartIndex++;
			}
			mergedIndex++;
		}
		while (leftPartIndex <= leftMiddle && rightPartIndex <= right) {
			if (helpA[leftPartIndex].compareTo(helpA[rightPartIndex]) < 0) {
				a[mergedIndex] = helpA[leftPartIndex];
				leftPartIndex++;
			} else {
				a[mergedIndex] = helpA[rightPartIndex];
				rightPartIndex++;
			}
			mergedIndex++;
		}
		// ... 3 times 2 TODO

		while (leftPartIndex <= leftMiddle)

		{
			a[mergedIndex] = helpA[leftPartIndex];
			leftPartIndex++;
			mergedIndex++;
		}
		while (middlePartIndex <= rightMiddle) {
			a[mergedIndex] = helpA[middlePartIndex];
			middlePartIndex++;
			mergedIndex++;
		}
		while (rightPartIndex <= right) {
			a[mergedIndex] = helpA[rightPartIndex];
			rightPartIndex++;
			mergedIndex++;
		}
	}

	public void sortiereMitCountingSortInstabil(int[] a, int range) {

		// int countingArray[] = new int[range]; // Initialisiere genügend viele Zähler
		// for (int i = 0; i < a.length; i++) { // Zähle, wie oft jedes Element in a
		// vorkommt
		// countingArray[a[i]]++;
		// }
		// for (int j = 1; j < range; j++) { // Gehe zu Teilsummen über
		// countingArray[j] += countingArray[j - 1];
		// }
		// int[] helpA = new int[a.length];
		// System.arraycopy(a, 0, helpA, 0, a.length); // Erzeuge Kopie der Eingabe a

		// // Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
		// for (int i = helpA.length - 1; i >= 0; i--) { // absteigend, für jede Zahl in
		// range...
		// a[countingArray[helpA[i]] - 1] = helpA[i]; // schreibe Zahl so häufig, wie in
		// Teilsumme angegeben
		// countingArray[helpA[i]]--;
		// }
		// // Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
		// int j = 0;
		// for (int i = 0; i < range; i++) // aufsteigend, für jede Zahl in range...
		// while (j < countingArray[i]) // schreibe Zahl so häufig, wie in Teilsumme
		// angegeben
		// a[j++] = i;
		// }

		int[] counts = new int[range]; // Initualisiere genügend viele Zähler
		for (int i = 0; i < a.length; i++) { // Zähle, wie oft jedes Element in a
			counts[a[i]]++;
		}
		for (int j = 1; j < range; j++) { // Gehe zu Teilsummen über
			counts[j] += counts[j - 1];
		}
		// Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
		int j = 0;
		for (int i = 0; i < range; i++) { // aufsteigend, für jede Zahl in range...
			while (j < counts[i]) { // schreibe Zahl so häufig, wie in Teilsumme angegeben
				a[j++] = i;
			}
		}
	}

	public static void sortiereMitCountingSortStabil(int[] a, int range) { // non-negative input assumed

		int countingArray[] = new int[range]; // Initualisiere genügend viele Zähler
		for (int i = 0; i < a.length; i++) { // Zähle, wie oft jedes Element in a
			countingArray[a[i]]++;
		}
		for (int j = 1; j < range; j++) { // Gehe zu Teilsummen über
			countingArray[j] += countingArray[j - 1];
		}
		int[] helpA = new int[a.length];
		System.arraycopy(a, 0, helpA, 0, a.length); // Erzeuge Kopie der Eingabe a

		// Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
		for (int k = helpA.length - 1; k >= 0; k--) { // absteigend, für jede Zahl in // a...
			a[countingArray[helpA[k]] - 1] = helpA[k]; // schreibe Zahl so häufig, wie
			countingArray[helpA[k]]--; // in Teilsumme angegeben
		}
	}

	private static void sortiereMitCountingSortFuerStelle(int[] a, int stelle, int basis) {
		int[] countingArray = new int[basis]; // Initialisiere genügend viele Zähler
		for (int i = 0; i < a.length; i++) {
			int digit = getDigit(a[i], stelle, basis);
			countingArray[digit]++;
		}
		for (int j = 1; j < countingArray.length; j++) {
			countingArray[j] += countingArray[j - 1];
		}

		int[] helpA = new int[a.length];
		System.arraycopy(a, 0, helpA, 0, a.length);

		for (int i = helpA.length - 1; i >= 0; i--) {
			int digit = getDigit(helpA[i], stelle, basis);

			a[countingArray[digit] - 1] = helpA[i];
			countingArray[digit]--;
		}

		int j = 0;
		for (int i = 0; i < countingArray.length; i++)
			while (j < countingArray[i])
				a[j++] = i;
	}

	// Sort the numbers beginning with least-significant digit
	public static int[] sortiereMitRadixSort(int[] input, int basis) {
		int max = (int) getMax(input) + 1;

		for (int stelle = 1; stelle <= max; stelle *= 10) {
			// Use counting sort at each digit's place
			sortiereMitCountingSortFuerStelle(input, stelle, basis);
		}
		return input;
	}

	// @TODO: fix bucket sorting
	// public void sortiereMitBucketSort(T[] a, int numBuckets) {

	// List<int[]> bucketList = new LinkedList<int[]>();
	// for (int i = 0; i < a.length; i++) {
	// putIntoBucket(a[i], bucketList);
	// }
	// for (int i = 0; i < numBuckets; i++) {
	// sortiereMitBucketSort(a, numBuckets);
	// }
	// }

	public void sortiereMitRadixSortInline(int[] a) {

		int i, m = a[0], exp = 1, n = a.length;
		int[] b = new int[10];
		for (i = 1; i < n; i++)
			if (a[i] > m)
				m = a[i];
		while (m / exp > 0) {
			int[] bucket = new int[10];

			for (i = 0; i < n; i++)
				bucket[(a[i] / exp) % 10]++; // Inkrementiere Counter des Buckets von a[i]
			for (i = 1; i < 10; i++)
				bucket[i] += bucket[i - 1]; // s. CountingSort
			for (i = n - 1; i >= 0; i--)
				b[--bucket[(a[i] / exp) % 10]] = a[i];
			for (i = 0; i < n; i++)
				a[i] = b[i];
			exp *= 10;
		}
	}

	private static int getMax(int[] input) {
		int max = input[0];
		for (int i = 1; i < input.length; i++) {
			if (input[i] > max)
				max = input[i];
		}
		return max;
	}

	private static int getDigit(int value, int stelle, int basis) {
		return ((value / stelle) % basis);
	}


	public void sortiere(T[] a, int begin, int end, sort_algorithm mysortalg) {
		int[] b = new int[a.length];
		for (int i = 0; i < a.length; i++) {
			b[i] = ((Integer) a[i]).intValue();
		}
		switch (mysortalg) {
			case BUBBLESORT -> bubbleSortFor(a);
			case SELECTIONSORT -> selectionSort(a);
			case INSERTIONSORT -> insertionSort(a);
			// case MERGESORT -> sortiereMitMergeSort(a, new int[a.length], begin, end);
			case MERGESORT -> mergeSort(a);
			case THREEWAYMERGESORT -> sortiereMit3WayMergeSort(a, Arrays.copyOf(a, a.length), begin, end);
			case QUICKSORT -> sortiereMitQuicksort(a, begin, end);
			case QUICKSORT_AUS_BESCHREIBUNG -> sortiereMitQuicksortAusBeschreibung(a, begin, end);
			case QUICKSORT_AUS_VORLESUNG -> sortiereMitQuickSortAusVorlesung(a, begin, end);
			// // case BUCKETSORT: // //@TODO: fix bucket sorting
			// // sortiereMitBucketSort(a, 10);
			case COUNTINGSORTINSTABIL -> sortiereMitCountingSortInstabil(b, getMax(b) + 1); // @TODO:negatives
			case COUNTINGSORT -> sortiereMitCountingSortStabil(b, getMax(b) + 1); // @TODO:negatives
			case RADIXSORT -> sortiereMitRadixSort(b, 10);
			case RADIXSORTINLINE -> sortiereMitRadixSortInline(b);
		}
	}

	public static void main(String[] args) {
		if (args.length == 1) {
			System.out.println("Bitte geben Sie die Anzahl der Elemente an, die sortiert werden sollen.");
		}
		Integer[] global_testArray = new Integer[] { 99, 0, 33, 27, 87, 80, 65, 77, 39, 88 };
		// Integer[] global_testArray = Arrays.copyOf(new Integer[]{99, 0, 33, 27, 87,
		// 80, 65, 77, 39, 88}, 7);
		Integer[] sorted_global_testArray = new Integer[] { 0, 27, 33, 39, 65, 77, 80, 87, 88, 99 };
		System.out.println(global_testArray + "    ----- Zu sortierendes Array.");
		SotieralgorithmenGenerics<Integer> sorter = new SotieralgorithmenGenerics<Integer>();

		for (sort_algorithm alg : sort_algorithm.values()) {
			Integer[] testArrayCopy = Arrays.copyOf(global_testArray, global_testArray.length);
			// sortiereMitQuicksort(testArrayCopy,0, testArrayCopy.length-1);
			sorter.sortiere(testArrayCopy, 0, testArrayCopy.length - 1, alg);
			System.out.println(Arrays.toString(testArrayCopy) + "    ----- Sortiertes Array, mit " + alg.toString());
			if (!Arrays.equals(sorted_global_testArray, testArrayCopy)) {
				System.out.println("Fehler bei " + alg.toString());
			}
		}
	}
}

