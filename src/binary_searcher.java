/**
 * Created by blunck on 14.11.17.
 */
public class binary_searcher {
    public static void main(String[] args) {

//        Random r = new Random();
        System.out.println("5/2 = " + 5 / 2);
        // int[] test = {20, 40, 50, 80, 90};
        int[] test = {1, 4, 6, 7, 9, 11,12};
        // int[] test = {11,9,8,7,4};
        int ret = BinarySearchRec(test, 0, 0, test.length - 1);
        System.out.println("an oder nach Index: " + ret);
        ret = BinarySearchIterative(test, 0     , 0, test.length - 1);
        System.out.println("an oder nach Index: " + ret);
    }

    static int BinarySearchRec (int[] A, int searchvalue, int bottom, int top) {
        // Invarianten: searchvalue >= A[i] for all i < bottom,
        //              searchvalue < A[i] for all i > top
        if (top == bottom)
            return top;
        int mid = bottom +( (top - bottom)  / 2);
        if (A[mid] == searchvalue)
            return mid;
        else if (A[mid] > searchvalue)
            return BinarySearchRec(A, searchvalue, bottom, mid-1);
        else
            return BinarySearchRec(A, searchvalue, mid+1, top);
    }

    static int BinarySearchRecReverse (int[] A, int searchvalue, int bottom, int top) {
        // Invarianten: searchvalue >= A[i] for all i < bottom,
        //              searchvalue < A[i] for all i > top
        if (top == bottom)
            return top;
        int mid = bottom +( (top - bottom)  / 2);
        if (A[mid]==searchvalue)
            return mid;
        else if (A[mid] < searchvalue) //">" für aufsteigend statt absteigend sortieren
            return BinarySearchRecReverse(A, searchvalue, bottom, mid-1);
        else
            return BinarySearchRecReverse(A, searchvalue, mid+1, top);
    }


    static int BinarySearchIterative (int[] A, int searchvalue, int bottom, int top) {
        int mid=0;
        top = A.length-1;
        while (bottom < top) {
            // Invarianten: searchvalue >= A[i] for all i < bottom,
            //              searchvalue < A[i] for all i > top
            mid = bottom + ((top - bottom) / 2);
			if (A[mid] == searchvalue)
				return mid;
			else if (A[mid] > searchvalue)
					top = mid - 1;
			else
					bottom = mid + 1;
        }
        return top; }








}


