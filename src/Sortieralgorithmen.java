
// import static org.junit.Assert.assertEquals;
import java.util.Arrays;
import java.util.Vector;

public class Sortieralgorithmen {
    // Vector v;

    static boolean verbose = true;

    private static enum sort_algorithm {
        BUBBLESORT, INSERTIONSORT, SELECTIONSORT,
        MERGESORT, MERGESORTMITCOUNTERS, THREEWAYMERGESORT,
        QUICKSORT, QUICKSORT_AUS_BESCHREIBUNG, QUICKSORT_AUS_VORLESUNG,
        COUNTINGSORTINSTABIL, COUNTINGSORT,
        RADIXSORT, RADIXSORTINLINE,
        BUCKETSORT, NATURALMERGESORT
    }

    static public void bubbleSort(int[] a) {
        boolean swapped = false; // Vermerkt ob Vertauschung im Durchlauf
        int j = 0;
        do { // Beginn des Durchlaufes
            swapped = false;
            for (int i = 0; i < a.length - 1 - j; i++) {
                if (a[i] > a[i + 1]) { // Vergleiche Elemente
                    swap(a, i, i + 1); // Vertausche ggfs. Elemente
                    swapped = true; // Vermerkt:(mind. 1) Vertauschung passiert
                }
            }
            j++;
        } while (swapped); // Ende des Durchlaufes
    }

    static public void bubbleSortFor(int[] a) {
        for (int i = 0; i < a.length - 1; i++) {
            for (int j = 0; j < a.length - 1 - i; j++) {
                if (a[j] > a[j + 1]) { // Vergleiche Elemente
                    swap(a, j, j + 1); // Vertausche ggfs. Elemente
                }
            }
        }
    }

    static public void bubbleSortOpt(int[] a) {
        boolean swapped = false; // Vermerkt ob Vertauschung im Durchlauf
        int j = 0;
        do { // Beginn des Durchlaufes
            swapped = false;
            for (int i = 0; i < a.length - 1 - j; i++) {
                if (a[i] > a[i + 1]) { // Vergleiche Elemente
                    swap(a, i, i + 1); // Vertausche ggfs. Elemente
                    swapped = true; // Vermerkt:(mind. 1) Vertauschung passiert
                }
                j++;
            }
        } while (swapped); // Ende des Durchlaufes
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

    public static void insertionSort(int[] a) {
        for (int i = 1; i < a.length; i++) {
            int toInsert = a[i]; // einzufügender Wert a[i] merken
            int decreasingIndex = i - 1; // Suche nach insertion point rueckwaerts.
            while ((decreasingIndex >= 0) && (toInsert < a[decreasingIndex])) {
                a[decreasingIndex + 1] = a[decreasingIndex];// eins nach rechts schieben
                decreasingIndex--;// dann decreasingIndex eins nach links "schieben".
            }
            a[decreasingIndex + 1] = toInsert;
        }
    }

    public static void selectionSort(int[] a) {
        for (int i = 0; i < a.length - 1; i++) { // Durchlaufe Array
            int minElementIndex = i;
            for (int j = i + 1; j < a.length; j++) { // Durchlaufe unsortierten Teil des Arrays
                if (a[j] < a[minElementIndex]) {// Falls kleinstes gefunden
                    minElementIndex = j; // …Merken!
                }
            }
            swap(a, i, minElementIndex); // Tausche kleinstes aus unsortiertem Teil-Arrays an den Anfange des
                                         // Teil-Arrays
        }
    }

    public static void mergeSort(int[] a) {
        int[] helpa = new int[a.length];
        doMergeSort(a, 0, a.length - 1, helpa);
    }

    public static void doMergeSort(int[] a, int left, int right, int[] helpa) {
        if (right - left > 0) {
            int middle = (left + right) / 2;
            doMergeSort(a, left, middle, helpa); // Sortiere a[left,…,middle]
            doMergeSort(a, middle + 1, right, helpa); // Sortiere a[middle+1,…,right]
            mergeParts(a, left, middle, right, helpa); // Füge die 2 Teile zusammen
        }
    }

    static void sortiereMitQuicksort(int[] a, int min,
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
                while (a[li] < a[m]) {
                    li++;
                }
                while (a[re] > a[m]) {
                    re--;
                }
                if (li <= re) {
                    int hilfe = a[li];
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

    public static void sortiereMitQuicksortAusBeschreibung(int[] a, int begin,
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
            int pivot = a[m];
            while (li <= re) {
                while (a[li] < pivot) {
                    li++;
                }
                while (a[re] > pivot) {
                    re--;
                }
                if (li <= re) {
                    int hilfe = a[li];
                    a[li] = a[re];
                    a[re] = hilfe;
                    li++;
                    re--;
                }
            }
            if (verbose)
                System.out.println("partitionierter Teil ist nun: "
                        + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));

            sortiereMitQuicksortAusBeschreibung(a, begin, re);
            sortiereMitQuicksortAusBeschreibung(a, li, end);
        }
    }

    public static void sortiereMitQuickSortAusVorlesung(int[] a, int begin, int end) {
        if (verbose)
            System.out.println("Aufruf von sortiereMitQuickSortAusVorlesung: \n"
                    + "begin = " + begin + " und end = " + end + ".");

        if (end - begin > 0) {
            int pivotIndex = partitioniere(a, begin, end);
            sortiereMitQuickSortAusVorlesung(a, begin, pivotIndex - 1);
            sortiereMitQuickSortAusVorlesung(a, pivotIndex + 1, end);
        }
    }

    private static int partitioniere(int[] a, int left, int right) {
        int pivotValue = choosePivot(a, left, right);

        if (verbose)
            System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
        if (verbose)
            System.out.println("left: " + left + " right:" + right + " pivotValue:" + pivotValue);

        int i = left - 1;
        for (int j = left; j < right; j++) {
            if (a[j] <= pivotValue) {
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

    private static void swap(int[] a, int i, int j) {
        if (verbose)
            System.out.println("swap " + a[i] + " " + a[j]);
        int temp = a[j];
        a[j] = a[i];
        a[i] = temp;
    }

    private static int choosePivot(int[] a, int left, int right) {
        return a[right];
    }

    public static void sortiereMitMergeSort(int[] a, int[] helpA, int begin, int end) {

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

    // sortieremitMergeSort returning number of comparisons made
    public static int sortiereMitMergeSortCountingComparisons(int[] a, int[] helpA, int begin, int end) {
        int comparisons = 0;
        if (end - begin > 0) {
            int middle = (begin + end) / 2;
            comparisons += sortiereMitMergeSortCountingComparisons(a, helpA, begin, middle);
            comparisons += sortiereMitMergeSortCountingComparisons(a, helpA, middle + 1, end);
            comparisons += mergeParts(a, begin, middle, end, helpA);
        }
        return comparisons;
    }

    // Natural merge sort using method mergeParts
    public static void sortiereMitNaturalMergeSort(int[] a, int[] helpA, int begin, int end) {
        boolean sorted = false;
        while (!sorted) {
            sorted = true;
            int left = begin;
            while (left < end) {
                int mid = left;
                while (mid < end && a[mid] <= a[mid + 1]) {
                    mid++;
                }
                if (mid == end) {
                    break; // Reached the end, no more merges needed
                }
                int right = mid + 1;
                while (right < end && a[right] <= a[right + 1]) {
                    right++;
                }
                mergeParts(a, left, mid, right, helpA);
                sorted = false; // At least one merge happened, so we need another pass
                left = right + 1;
            }
        }
    }

    // mergeparts returning number of comparisons made
    public static int mergeParts(int[] a, int leftEnd, int middle, int rightEnd, int[] helpA) {
        int comparisons = 0;
        for (int i = leftEnd; i <= rightEnd; i++) {
            helpA[i] = a[i];
        }
        int leftIndex = leftEnd;
        int rightIndex = middle + 1;
        int outIndex = leftEnd;
        while (leftIndex <= middle && rightIndex <= rightEnd) { // alternative: use for-loop
            comparisons++;
            if (helpA[leftIndex] < helpA[rightIndex]) {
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
            a[outIndex] = helpA[rightIndex];
            outIndex++;
            rightIndex++;
        }
        return comparisons;
    }

    private static void merge(int[] a, int[] helpA, int left, int middle, int right) {
        int leftPartIndex = left;
        int rightPartIndex = middle + 1;
        int mergedIndex = left;
        for (int j = left; j <= right; j++) {
            helpA[j] = a[j];
        }

        while (leftPartIndex <= middle && rightPartIndex <= right) {
            if (helpA[leftPartIndex] > helpA[rightPartIndex]) {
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

    public static void sortiereMit3WayMergeSort(int[] a, int[] helpA, int begin, int end) {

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

    public static void merge3way(int[] a, int[] helpA, int begin, int leftMiddle, int rightMiddle, int end) {
        for (int i = begin; i <= end; i++)
            helpA[i] = a[i];
        int i = begin, j = leftMiddle + 1, k = rightMiddle + 1, out = begin;

        while (i <= leftMiddle && j <= rightMiddle && k <= end) {
            if (helpA[i] <= helpA[j] && helpA[i] <= helpA[k])
                a[out++] = helpA[i++];
            else if (helpA[j] <= helpA[i] && helpA[j] <= helpA[k])
                a[out++] = helpA[j++];
            else
                a[out++] = helpA[k++];
        }
        while (i <= leftMiddle && j <= rightMiddle)
            a[out++] = (helpA[i] <= helpA[j]) ? helpA[i++] : helpA[j++];
        while (i <= leftMiddle && k <= end)
            a[out++] = (helpA[i] <= helpA[k]) ? helpA[i++] : helpA[k++];
        while (j <= rightMiddle && k <= end)
            a[out++] = (helpA[j] <= helpA[k]) ? helpA[j++] : helpA[k++];
        while (i <= leftMiddle)
            a[out++] = helpA[i++];
        while (j <= rightMiddle)
            a[out++] = helpA[j++];
        while (k <= end)
            a[out++] = helpA[k++];
    }

    private static void merge3wayOwn(int[] a, int[] helpA, int left, int leftMiddle, int rightMiddle, int right) {
        int leftPartIndex = left;
        int middlePartIndex = leftMiddle + 1;
        int rightPartIndex = rightMiddle + 1;
        int mergedIndex = left;
        for (int j = left; j <= right; j++) {
            helpA[j] = a[j];
        }
        while (leftPartIndex <= leftMiddle && middlePartIndex <= rightMiddle && rightPartIndex <= right) {
            if (helpA[leftPartIndex] < helpA[middlePartIndex] && helpA[leftPartIndex] < helpA[rightPartIndex]) {
                a[mergedIndex] = helpA[leftPartIndex];
                leftPartIndex++;
            } else if (helpA[middlePartIndex] < helpA[rightPartIndex]) {
                a[mergedIndex] = helpA[middlePartIndex];
                middlePartIndex++;
            } else {
                a[mergedIndex] = helpA[rightPartIndex];
                rightPartIndex++;
            }
            mergedIndex++;
        }
        while (leftPartIndex <= leftMiddle && middlePartIndex <= rightMiddle) {
            if (helpA[leftPartIndex] < helpA[middlePartIndex]) {
                a[mergedIndex] = helpA[leftPartIndex];
                leftPartIndex++;
            } else {
                a[mergedIndex] = helpA[middlePartIndex];
                middlePartIndex++;
            }
            mergedIndex++;
        }
        while (leftPartIndex <= leftMiddle && rightPartIndex <= right) {
            if (helpA[leftPartIndex] < helpA[rightPartIndex]) {
                a[mergedIndex++] = helpA[leftPartIndex++];
            } else {
                a[mergedIndex++] = helpA[rightPartIndex++];
            }
        }
        while (middlePartIndex <= rightMiddle && rightPartIndex <= right) {
            if (helpA[middlePartIndex] < helpA[rightPartIndex]) {
                a[mergedIndex++] = helpA[middlePartIndex++];
            } else {
                a[mergedIndex++] = helpA[rightPartIndex++];
            }
            // ... 3 times 2 TODO

            while (leftPartIndex <= leftMiddle) {
                a[mergedIndex++] = helpA[leftPartIndex++];
            }
            // ... anolog für middlePartIndex und rightPartIndex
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

    }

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

    public static void countingSortInstabil(int[] a, int range) {
        int counts[] = new int[range]; // Initualisiere genügend viele Zähler
        for (int i = 0; i < counts.length; i++) {
            counts[i] = 0;
        }
        for (int i = 0; i < a.length; i++) { // Zähle, wie oft jedes Element in a counts[a[i]]++;
            counts[a[i]]++;
        }
        for (int j = 1; j < range; j++) { // Gehe zu Teilsummen über
            counts[j] += counts[j - 1];
        }
        // Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
        int j = 0;
        for (int i = 0; i < range; i++) // aufsteigend, für jede Zahl in range...
            while (j < counts[i]) // schreibe Zahl so häufig, wie in Teilsumme angegeben
                a[j++] = i; // angegeben
    }

    public static void countingSortStabil(int[] a, int range) { // non-negative input assumed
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

    private static void countingSortForDigit(int[] a, int stelle, int basis) {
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

    public static int[] radixSort(int[] input, int basis) {
        // Sortiere Eingabezahlen, beginnend mit letzer=unwichtigster Stelle
        int max = getMax(input) + 1; // Bestimme Anzahl an Stellen in Eingabe
        for (int stelle = 1; stelle <= max; stelle *= 10)
            // Counting-Sortiere nach aktueller Stelle
            countingSortForDigit(input, stelle, basis);
        return input;
    }

    // @TODO: fix bucket sorting
    // public static void sortiereMitBucketSort(int[] a, int numBuckets) {

    // List<int[]> bucketList = new LinkedList<int[]>();
    // for (int i = 0; i < a.length; i++) {
    // putIntoBucket(a[i], bucketList);
    // }
    // for (int i = 0; i < numBuckets; i++) {
    // sortiereMitBucketSort(a, numBuckets);
    // }
    // }

    public static void sortiereMitRadixSortInline(int[] a) {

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

    private static int getMax(int[] a) {
        int max = a[0];
        for (int i = 1; i < a.length; i++) {
            if (a[i] > max)
                max = a[i];
        }
        return max;
    }

    private static int getDigit(int value, int stelle, int basis) {
        return ((value / stelle) % basis);
    }

    public static void sortiere(int[] a, int begin, int end, sort_algorithm mysortalg) {
        switch (mysortalg) {
            case BUBBLESORT -> bubbleSortFor(a);
            case SELECTIONSORT -> selectionSort(a);
            case INSERTIONSORT -> insertionSort(a);
            // case MERGESORT -> sortiereMitMergeSort(a, new int[a.length], begin, end);
            case MERGESORT -> mergeSort(a);
            case THREEWAYMERGESORT -> sortiereMit3WayMergeSort(a, new int[a.length], begin, end);
            case QUICKSORT -> sortiereMitQuicksort(a, begin, end);
            case QUICKSORT_AUS_BESCHREIBUNG -> sortiereMitQuicksortAusBeschreibung(a, begin, end);
            case QUICKSORT_AUS_VORLESUNG -> sortiereMitQuickSortAusVorlesung(a, begin, end);
            // // case BUCKETSORT: // //@TODO: fix bucket sorting
            // // sortiereMitBucketSort(a, 10);
            case COUNTINGSORTINSTABIL -> countingSortInstabil(a, getMax(a) + 1); // @TODO:negatives
            case COUNTINGSORT -> countingSortStabil(a, getMax(a) + 1); // @TODO:negatives
            case RADIXSORT -> radixSort(a, 10);
            case RADIXSORTINLINE -> sortiereMitRadixSortInline(a);
            case NATURALMERGESORT -> sortiereMitNaturalMergeSort(a, new int[a.length], begin, end);
            case MERGESORTMITCOUNTERS -> {
                int comparisons = sortiereMitMergeSortCountingComparisons(a, new int[a.length], begin, end);
                System.out.println("Anzahl der Vergleiche bei MergeSort: " + comparisons);
            }
            default -> System.out.println("Fehler: unbekannter Sortieralgorithmus.");
        }
    }

    public static void main(String[] args) {
        if (args.length == 1) {
            System.out.println("Bitte geben Sie die Anzahl der Elemente an, die sortiert werden sollen.");
        }
        // int[] a = {87, 80, 65, 77, 39, 88, 22,11};
        int[] global_testArray = { 99, 0, 33, 27, 87, 80, 65, 77, 39, 88 };
        int[] sorted_global_testArray = { 0, 27, 33, 39, 65, 77, 80, 87, 88, 99 };
        // int[] a = {87, 80, 65, 77, 39, 88, 22,11,15};
        // int[] a = {20, 40, 30, 50, 30, 50};
        int[] a = { 40, 20, 7, 80, 60, 50, 10, 30, 17, 42 };
        global_testArray = a;
        System.out.println(Arrays.toString(global_testArray) + "    ----- Zu sortierendes Array.");
        for (sort_algorithm alg : sort_algorithm.values()) {
            int[] testArrayCopy = Arrays.copyOf(global_testArray, global_testArray.length);
            // sortiereMitQuicksort(testArrayCopy,0, testArrayCopy.length-1);
            // sortiereMitNaturalMergeSort(testArrayCopy, new int[testArrayCopy.length], 0,
            // testArrayCopy.length - 1);
            sortiere(testArrayCopy, 0, testArrayCopy.length - 1, alg);
            System.out.println(Arrays.toString(testArrayCopy) + "    ----- Sortiertes Array, mit " + alg.toString());
            if (!Arrays.equals(sorted_global_testArray, testArrayCopy)) {
                System.out.println("Fehler bei " + alg.toString());
            }
        }
    }
}
