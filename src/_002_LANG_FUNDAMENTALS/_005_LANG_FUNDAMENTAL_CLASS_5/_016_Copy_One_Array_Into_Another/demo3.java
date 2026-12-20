package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._016_Copy_One_Array_Into_Another;

// shallow copy of 1D array
public class demo3 {
    public static void main(String[] args) {
        int[] A={1,2,3,4,5};

        int[] B=A.clone(); // A ka clone bana ke B mein dal do

        B[1]=99;
        System.out.println("A[1] = "+A[1]+", B[1] = "+B[1]);
    }
}
