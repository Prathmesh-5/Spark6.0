package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._016_Copy_One_Array_Into_Another;

// deep copy for 2D Array
public class demo6 {
    public static void main(String[] args) {

        int[][] A={
                {1,2,3},
                {4,5},
                {6,7,8,9}
        };

        int[][] B=new int[A.length][];

        for(int i=0;i<A.length;i++){
            B[i]=A[i].clone();
        }

        // Sirf B ka element change kiya
        B[0][0] = 99;

        System.out.println("A[0][0] = " + A[0][0]); // Output: 8 (A bilkul safe hai!)
        System.out.println("B[0][0] = " + B[0][0]); // Output: 99
    }
}
