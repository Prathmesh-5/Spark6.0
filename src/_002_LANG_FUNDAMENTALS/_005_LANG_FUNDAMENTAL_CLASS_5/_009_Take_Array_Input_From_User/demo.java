package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._009_Take_Array_Input_From_User;
import java.util.Scanner;

public class demo {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        int[] arr={4,2,6,7};
        for(int x:arr){
            System.out.println(x);
        }

        int[] arr1=new int[6];
        for(int i=0;i<arr1.length;i++){
            System.out.println("enter "+i+" element : ");
            arr1[i]=sc.nextInt();
        }
        for(int y:arr1){
            System.out.println(y);
        }

        sc.close();
    }
}
