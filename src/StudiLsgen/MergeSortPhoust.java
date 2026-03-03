package StudiLsgen;

public class MergeSortPhoust {

  public static void main(String[] args) {

    int[] array = { 99, 0, 33, 27, 87, 80, 65, 77, 39, 88 };

    System.out.println("Before:");
    printArrayBefore(array);

    mergeSort(array);

    System.out.println("\nAfter:");
    printArrayAfter(array);
  }


  private static void mergeSort(int[] inputArray) {

    if (inputArray.length < 2) {
      return;
    }

    int midIndex = inputArray.length / 2;
    int[] linkeHaelfte = new int[midIndex];
    int[] rechteHaelfte = new int[inputArray.length - midIndex];

    for (int i = 0; i < midIndex; i++) {
      linkeHaelfte[i] = inputArray[i];
    }
    for (int i = midIndex; i < inputArray.length; i++) {
      rechteHaelfte[i - midIndex] = inputArray[i];
    }

    mergeSort(linkeHaelfte);
    mergeSort(rechteHaelfte);



    merge(inputArray, linkeHaelfte, rechteHaelfte);
  }

  private static void merge (int[] inputArray, int[] linkeSeite, int[] rechteSeite) {
    int leftSize = linkeSeite.length;
    int rightSize = rechteSeite.length;

    int i = 0, j = 0, k = 0;

    while (i < leftSize && j < rightSize) {
      if (linkeSeite[i] <= rechteSeite[j]) {
        inputArray[k] = linkeSeite[i];
        i++;

      }
      else {
        inputArray[k] = rechteSeite[j];
        j++;
      }
      k++;
    }

    while (i < leftSize) {
      inputArray[k] = linkeSeite[i];
      i++;
      k++;
    }

    while (j < rightSize) {
      inputArray[k] = rechteSeite[j];
      j++;
      k++;
    }

  }
  private static void printArrayBefore(int[] numbers) {
	    for (int i = 0; i <numbers.length ; i++) {
	      System.out.print(numbers[i]+" ");
	    }
	  }

  private static void printArrayAfter(int[] numbers) {
    for (int i = numbers.length-1; i >=0 ; i--) {
      System.out.print(numbers[i]+" ");
    }
  }

}
