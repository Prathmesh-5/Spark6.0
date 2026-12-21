package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._018_Reverse_Array;
import java.util.Arrays;

public class aum {
    public static void main(String[] args) {
        int[] arr={1,2,3,4,5,6};

        int start=0,end= arr.length-1;

        while(start<end){
            int temp=arr[start];
            arr[start]=arr[end];
            arr[end]=temp;
            
            start++;end--;
        }

        for(int x:arr) System.out.print(x+" ");
    }
}
