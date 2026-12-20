package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._016_Copy_One_Array_Into_Another;

// deep copy for 1D array
public class demo5 {
    public static void main(String[] args) {
        int[] A = {1, 2, 3, 4, 5};
        int[] B = A.clone(); // Naya array ban gaya (values copy hui)

        B[0] = 99; // Sirf B ko change kiya

        System.out.println("A[0] = " + A[0]); // Output: 1 (A par koi asar nahi)
        System.out.println("B[0] = " + B[0]); // Output: 99
    }
}
