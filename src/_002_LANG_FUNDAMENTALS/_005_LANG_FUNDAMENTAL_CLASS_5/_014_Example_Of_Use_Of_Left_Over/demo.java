package _002_LANG_FUNDAMENTALS._005_LANG_FUNDAMENTAL_CLASS_5._014_Example_Of_Use_Of_Left_Over;

import java.util.*;

public class demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter number : ");
        int x=sc.nextInt();
        System.out.println("number = "+x);

        System.out.println("enter name : ");

        sc.nextLine();  // using left over
        String name=sc.nextLine();

        System.out.println("name is: "+name);


        sc.close();
    }
}
