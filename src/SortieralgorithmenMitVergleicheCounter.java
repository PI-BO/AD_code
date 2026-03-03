import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;

public class SortieralgorithmenMitVergleicheCounter {

    private static void countingSort(int[] a, int stelle, int basis){
        int[] countingArray = new int[basis];  //Initualisiere genügend viele Zähler
        for(int i=0; i < a.length; i++){
            int digit = getDigit(a[i], stelle, basis);
            countingArray[digit]++;
        }
        for(int j=1; j < countingArray.length; j++){
            countingArray[j] += countingArray[j-1];
        }

        int[] helpA = new int[a.length];
        System.arraycopy(a,0,helpA,0,a.length);

        for(int i = helpA.length-1; i >= 0; i--){
            int digit = getDigit(a[i], stelle, basis);

            a[countingArray[digit]-1] = helpA[i];
            countingArray[digit]--;
        }

        int j = 0;
        for (int i = 0; i < countingArray.length; i++)
            while (j < countingArray[i])
                a[j++] = i;
    }

    public static void countingSortStable(int[] a, int range) {

        int countingArray[] = new int[range];  //Initualisiere genügend viele Zähler
        for (int i = 0; i < a.length; i++) {  //Zähle, wie oft jedes Element in a vorkommt
            countingArray[a[i]]++;
        }
        for (int j = 1; j < range; j++) {   // Gehe zu Teilsummen über
            countingArray[j] += countingArray[j-1];
        }
        int[] helpA = new int[a.length];
        System.arraycopy(a,0,helpA,0,a.length); //Erzeuge Kopie der Eingabe a

        //Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
        for(int i = helpA.length-1; i >= 0; i--) { // absteigend, für jede Zahl in range...
            a[countingArray[helpA[i]] - 1] = helpA[i]; //schreibe Zahl so häufig, wie in Teilsumme angegeben
            countingArray[helpA[i]]--;
        }
        //Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
        int j = 0;
        for (int i = 0; i < range; i++)  //aufsteigend, für jede Zahl in range...
            while (j < countingArray[i]) //schreibe Zahl so häufig, wie in Teilsumme angegeben
                a[j++] = i;
    }



    //Studentlösung mit mehr Swaps als nötig, aber korrekt
    public static int sortiereMitQuicksortAusBeschreibungTrzpiot(int[] a, int begin,
                                                          int end) {
        int vergleicheCounter = 0;
        int swapsCounter = 0;

        System.out.println("Aufruf von sortiereMitQuicksortAusBeschreibungTrzpiot: \n"
                + "begin = " + begin + " und end = " + end + ".");
        if (end - begin <= 0) {
            System.out.println("(Teil-)Array ist sortiert.");
        } else {
            int li = begin;
            int re = end;
            int m = (begin + end) / 2;
            System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
            System.out.println("Der Index des Pivot-Elementes ist " + m + ". Pivot-Element ist " + a[m]);
            int pivot = a[re];
            vergleicheCounter++;
            while (li <= re) {
                vergleicheCounter++;
                if ((a[li] < pivot)) {
                    li++;
                } else {
                    swap(a, li, re);
                    swapsCounter++;

                    li++;
                    re--;
                }
                vergleicheCounter++;
                if (a[re] > pivot)
                    re++;
            }
            System.out.println("partitionierter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));

            vergleicheCounter +=
                    sortiereMitQuicksortAusBeschreibungTrzpiot(a, begin, re)
                            +
                            sortiereMitQuicksortAusBeschreibungTrzpiot(a, li, end);
        }
        System.out.println("Anzahl Elementvergleiche für Aufruf mit : " + "begin = " + begin + " und end = " + end + ": " + vergleicheCounter);
//        System.out.println("Anzahl Swaps für Aufruf mit : " + "begin = " + begin + " und end = " + end + ": " + swapsCounter);
        return swapsCounter;
    }


    public static int sortiereMitQuicksortAusBeschreibung(int[] a, int begin,
                                                           int end) {
        int vergleicheCounter = 0;
        int swapsCounter = 0;
        System.out.println("Aufruf von sortiereMitQuicksortAusBeschreibung: \n"
                + "begin = " + begin + " und end = " + end + ".");
        if (end - begin <= 0) {
            System.out.println("(Teil-)Array ist sortiert.");
        } else {
            int li = begin;
            int re = end;
            int m = (begin + end) / 2;
            System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
            System.out.println("Der Index des Pivot-Elementes ist " + m + ". Pivot-Element ist " + a[m]);
            int pivot = a[m];
            vergleicheCounter++;
            while (li <= re) {
                vergleicheCounter++;
                while (a[li] < pivot) {
                    li++;
                    vergleicheCounter++;
                }
                vergleicheCounter++;
                while (a[re] > pivot) {
                    re--;
                    vergleicheCounter++;
                }
                if (li <= re) {
                    int hilfe = a[li];
                    a[li] = a[re];
                    a[re] = hilfe;
                    li++;
                    re--;
                    swapsCounter++;
                }
            }

            vergleicheCounter +=
                    sortiereMitQuicksortAusBeschreibung(a, begin, re)
                            +
                            sortiereMitQuicksortAusBeschreibung(a, li, end);
        }
        System.out.println("partitionierter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end + 1)));
        System.out.println("Anzahl Elementvergleiche für Aufruf mit : " + "begin = " + begin + " und end = " + end + ": " + vergleicheCounter);
//        System.out.println("Anzahl Swaps für Aufruf mit : " + "begin = " + begin + " und end = " + end + ": " + swapsCounter);
        return vergleicheCounter;
    }

    public static int sortiereMitQuickSortAusVorlesung(int[] a, int begin, int end) {
        System.out.println("Aufruf von sortiereMitQuickSortAusVorlesung: \n"
                + "begin = " + begin + " und end = " + end + ".");
        int vergleicheCounter = 0;

        if (end - begin > 0) {
            int[] vergleicheArray = {0};
            IntegerParm vergleiche = new IntegerParm();
            int pivotIndex = partitioniere(a, begin, end,vergleicheArray);
            vergleicheCounter += vergleicheArray[0];
            vergleicheCounter += sortiereMitQuickSortAusVorlesung(a, begin, pivotIndex - 1);
            vergleicheCounter += sortiereMitQuickSortAusVorlesung(a, pivotIndex + 1, end);
        }
        return vergleicheCounter;
    }


    static class IntegerParm {
        public int vergleiche;
    }
    private static int partitioniere(int[] a, int left, int right,  int[] vergleiche) {
        int pivotValue = choosePivot(a, left, right);

        System.out.println("partitioniere nun: " + Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
        System.out.println("left: " + left + " right:" + right + " pivotValue:" + pivotValue);

        int i = left - 1;
        for (int j = left; j < right; j++) {
            vergleiche[0]++;
            if (a[j] <= pivotValue) {
                i++;
                swap(a, i, j);
            }
        }
        swap(a, i + 1, right);
        System.out.println("partitionierter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, left, right + 1)));
        return i + 1;

    }

    private static void swap(int[] a, int i, int j) {
        System.out.println("swap " + a[i] + " " + a[j]);
        int temp = a[j];
        a[j] = a[i];
        a[i] = temp;
    }

    private static int choosePivot(int[] a, int left, int right) {
        return a[right];
    }


    public static int sortiereMitMergeSort(int[] a, int[] helpA, int begin, int end) {
        System.out.println("Aufruf von sortiereMitMergeSort: \n"
                + "begin = " + begin + " und end = " + end + ".");

        int vergleicheCounter = 0;
        if (end - begin > 0) {
            int middle = (begin + end) / 2;
            vergleicheCounter = sortiereMitMergeSort(a, helpA, begin, middle) + sortiereMitMergeSort(a, helpA, middle + 1, end);
            vergleicheCounter += merge(a, helpA, begin, middle, end);
            System.out.println("left: " + begin + " end:" + end + " middle:" + middle);
            System.out.println("Gemergter Teil ist nun: " + Arrays.toString(Arrays.copyOfRange(a, begin, end)));
        }
        System.out.println("Anzahl Elementvergleiche für Aufruf mit : " + "begin = " + begin + " und end = " + end + ": " + vergleicheCounter);
        return vergleicheCounter;
    }

    private static int merge(int[] a, int[] helpA, int left, int middle, int right) {
        int vergleicheCounter = 0;
        int leftPartIndex = left;
        int rightPartIndex = middle + 1;
        int mergedIndex = left;
        for (int j = left; j <= right; j++) {
            helpA[j] = a[j];
        }

        while (leftPartIndex <= middle && rightPartIndex <= right) {
            if (helpA[leftPartIndex] < helpA[rightPartIndex]) {
                a[mergedIndex] = helpA[leftPartIndex];
                leftPartIndex++;
            } else {
                a[mergedIndex] = helpA[rightPartIndex];
                rightPartIndex++;
            }
            mergedIndex++;
            vergleicheCounter++;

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
        return vergleicheCounter;
    }


    public static void sortiere(int[] a, int begin, int end) {

        System.out.println(sortiereMitQuickSortAusVorlesung(a, begin, end));
//        sortiereMitQuicksortAusBeschreibungTrzpiot(a, begin, end);
//        sortiereMitQuickSortAusVorlesung(a, begin, end);
//        System.out.println(sortiereMitMergeSort(a, new int[a.length], begin, end));
    }

    public static void main(String[] args) {
//        int[] a = {87, 80, 65, 77, 39, 88};
        int[] a = {40, 20, 7, 80, 60, 50, 10, 30, 17, 42};
        System.out.println("Zu sortierendes Array:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        sortiere(a, 0, a.length - 1);
//        radixSort(a);
        System.out.println("");
        System.out.println("Sortiertes Array:");
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
    }




    public static void bucketSort(int[] a, int numBuckets) {
        List<int[]> bucketList = new LinkedList<int[]>();
        for (int i = 0; i < a.length; i++) {
            putIntoBucket(a[i], bucketList);
        }
        for (int i = 0; i < numBuckets; i++) {
            bucketSort(a, numBuckets);
        }
    }

    private static void putIntoBucket(int i, List<int[]> bucketList) {


    }

    public static void radixSort1(int[] a) {

        int i, m = a[0], exp = 1, n = a.length;
        int[] b = new int[10];
        for (i = 1; i < n; i++)
            if (a[i] > m)
                m = a[i];
        while (m / exp > 0) {
            int[] bucket = new int[10];

            for (i = 0; i < n; i++)
                bucket[(a[i] / exp) % 10]++;    //Inkrementiere Counter des Buckets von a[i]
            for (i = 1; i < 10; i++)
                bucket[i] += bucket[i - 1];     //s. CountingSort
            for (i = n - 1; i >= 0; i--)
                b[--bucket[(a[i] / exp) % 10]] = a[i];
            for (i = 0; i < n; i++)
                a[i] = b[i];
            exp *= 10;
        }
    }

    // Sort the numbers beginning with least-significant digit
    public static int[] radixSort(int[] a){

        // Largest place for a 32-bit int is the 1 billion's place
        for(int stelle=1; stelle <= 1000000000; stelle*= 10){
            // Use counting sort at each digit's place
            countingSort(a, stelle, 10);
        }
        return a;
    }



    private static int getDigit(int value, int stelle, int basis){
        return ((value/stelle) % basis);
    }

    public static int mergeParts(int[] a, int[] helpa, int left, int middle, int right) {
        for (int i = left; i <= right; i++) {
            helpa[i] = a[i];
        }
        int vergleicheCounter = 0;
        int i = left;
        int j = middle + 1;
        int k = left;
        while (i <= middle && j <= right) { //alternative: use for-loop
            if (helpa[i] < helpa[j]) {
                a[k] = helpa[i];
                i++;
            } else {
                a[k] = helpa[j];
                j++;
            }
            k++;
            vergleicheCounter++;
        }
        while (i <= middle) {                // Copy rest of first half, if needed
            a[k] = helpa[i];
            k++;
            i++;
        }
        while (j <= right) {                // Copy rest of second half, if needed
            a[k] = helpa[k];
            k++;
            j++;
        }
        return vergleicheCounter;
    }


    public static void sortiereKomplett(int[] a) {
//    sortiereMitMergeSort(a, new int[a.length], 0, a.length);
//        countingSort(a,0,100);
        radixSort(a);
    }
}
