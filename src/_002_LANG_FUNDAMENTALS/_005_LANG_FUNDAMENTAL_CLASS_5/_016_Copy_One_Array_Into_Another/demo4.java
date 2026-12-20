package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._016_Copy_One_Array_Into_Another;

// shallow copy of 2D array
public class demo4 {
    public static void main(String[] args) {

        int[][] A={
                {1,2,3},
                {4,5},
                {6,7,8,9}
        };

        int[][] B=A.clone();
        B[0][2]=99;
        System.out.println("A[0][2] = "+A[0][2]+", B[0][2] = "+B[0][2]);
    }
}
