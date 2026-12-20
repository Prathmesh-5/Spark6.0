package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._017_Sort_Array;
import java.util.Arrays;
import java.util.Collections;

public class demo {
    public static void main(String[] args) {
        int[] arr={6,3,5,2,8,7,5,9,1,0,2};

        // sorting in a range
        Arrays.sort(arr,4,8);
        for(int y:arr) System.out.print(y+" ");
        System.out.println();

        // sorting in asceniding order
        Arrays.sort(arr);
        for(int x:arr) System.out.print(x+" ");

        // sorting in decending order
        // int[] ke liye nahi hota only for wrapper class

    }
}
