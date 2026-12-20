package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._016_Copy_One_Array_Into_Another;

// Refrence Copy Of 1D Array
public class demo1 {
    public static void main(String[] args) {
        int[] A={1,2,3,4,5};
        int[] B=A;

        B[1]=99;
        System.out.println("A[1] = "+A[1]); // 99
    }
}
