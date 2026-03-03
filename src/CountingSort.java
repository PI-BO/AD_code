public class CountingSort {

    private static void countingSort(int[] a, int stelle, int basis){
        int[] countingArray = new int[basis];  //Initialisiere genügend viele Zähler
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

    public static void countingSort1(int[] a, int range) {

        int countingArray[] = new int[range];  //Initialisiere genügend viele Zähler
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

    public static void countingSort1VL(int[] a, int range) {
        int countingArray[] = new int[range];  //Initualisiere genügend viele Zähler
        for (int i = 0; i < countingArray.length; i++) {
            countingArray[i] = 0;
        }
        for (int i = 0; i < a.length; i++) {  //Zähle, wie oft jedes Element in a
            countingArray[a[i]]++;
        }
        for (int j = 1; j < range; j++) {   // Gehe zu Teilsummen über
            countingArray[j] += countingArray[2*j-1];
        }
        //Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
        int j = 0;
        for (int i = 0; i < range; i++)  //aufsteigend, für jede Zahl in range...
            while (j < countingArray[i]) //schreibe Zahl so häufig, wie in Teilsumme
                a[j++] = i;				  //angegeben
    }

    public static void countingSort1VLranged(int[] a) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int i = 0; i < a.length; i++) {
            if (a[i] < min)
                min = a[i];
            if (a[i] > max)
                max = a[i];
        }
        int range = max - min + 1;
        int countingArray[] = new int[range];  //Initualisiere genügend viele Zähler
        for (int i = 0; i < countingArray.length; i++) {
            countingArray[i] = 0;
        }
        for (int i = 0; i < a.length; i++) {  //Zähle, wie oft jedes Element in a
            countingArray[a[i] - min]++;
        }
        for (int j = 1; j < range; j++) {   // Gehe zu Teilsummen über
            countingArray[j] += countingArray[j-1];
        }
        //Schreibe nun sortiertes a auf Basis der berechneten Teilsummen
        int j = 0;
        for (int i = 0; i < range; i++)  //aufsteigend, für jede Zahl in range...
            while (j < countingArray[i]) //schreibe Zahl so häufig, wie in Teilsumme
                a[j++] = i + min;				  //angegeben
    }



    private static int getDigit(int value, int stelle, int basis){
        return ((value/stelle) % basis);
    }

    public static void main(String[] args) {
//        int[] a = {87, 80, 65, 77, 39, 88};
        int m1[] = {1, 17, 3, 1, 4, 9, 4, 4};
        int m2[] = {-1, 13, 3, -1, -4, 9, -4, 4};
//        int[] a = {40, 20, 7, 80, 60, 50, 10, 30, 17, 42};
        System.out.println("Zu sortierendes Array:");
        for (int i = 0; i < m1.length; i++) {
            System.out.print(m1[i] + " ");
        }
        countingSort1VLranged(m1);
        System.out.println("");
        System.out.println("Sortiertes Array:");
        for (int i = 0; i < m1.length; i++) {
            System.out.print(m1[i] + " ");
        }
    }

}
