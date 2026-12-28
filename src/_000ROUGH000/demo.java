package _000ROUGH000;
import java.util.*;

class ATM{
    private double balance=0.0;
    private final int upiPIN;

    ATM(int upiPIN){
        this.upiPIN=upiPIN;
    }

    void creditBalance(double amount,int upiPIN){
        if(upiPIN==this.upiPIN){
            balance+=amount;
            System.out.println("Avl. Balance = "+balance+" ₹");
        }
        else{
            System.out.println("❌ wrong upi pin");
        }
    }

    void getBalance(int upiPIN){
        if(upiPIN==this.upiPIN) {
            System.out.println("Avl. Balance = " + balance+" ₹");
        }
        else{
            System.out.println("❌ wrong upi pin");
        }
    }

    void debit(double amount,int upiPIN){
        if(upiPIN==this.upiPIN){
            if(balance>=amount) {
                balance -= amount;
                System.out.println("Avl. Balance = " +balance+" ₹");
            }
            else{
                System.out.println("Insufficient Balance!");
            }
        }
        else{
            System.out.println("❌ wrong upi pin");
        }
    }

}

public class demo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        ATM person1=new ATM(150872);
        person1.getBalance(150872);
        System.out.println();
        person1.debit(200,150872);
        System.out.println();
        person1.creditBalance(5500,150872);
        System.out.println();
        person1.debit(800,150872);
        System.out.println();
        person1.getBalance(1572);

        sc.close();
    }
}
