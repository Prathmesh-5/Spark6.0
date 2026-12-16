package ABHYAS.test6;
import java.util.*;

public class TestProduct {
    public static void main(String[] args) throws ProductNotFoundableException{
        Scanner sc = new Scanner(System.in);
        service s1=new service();
        System.out.println("enter product ID = ");
        int productID=sc.nextInt();
        s1.findProduct(productID);
        sc.close();
    }
}
