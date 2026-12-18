package _002_LANG_FUNDAMENTALS._004_LANG_FUNDAMENTAL_CLASS_4._005_Make_Atm_System;

public class demo {
    double avBal;
    void withdraw(double amount){
        if(avBal>=amount){
            avBal-=amount;
            System.out.println("withdrawing "+amount);
        }
        else System.out.println("insufficient balance in your account");
        System.out.println("available balance = "+avBal);

    }

    void credit(double amount){
        avBal+=amount;
        System.out.println("available balance = "+avBal);
    }
    public static void main(String[] args) {
        demo d=new demo();
        d.withdraw(200);
        d.credit(4500);
        d.withdraw(3000);
        d.withdraw(2400);
    }
}
