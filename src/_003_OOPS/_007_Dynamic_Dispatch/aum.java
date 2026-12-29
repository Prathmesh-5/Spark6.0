package _003_OOPS._007_Dynamic_Dispatch;

class Parent{
    void carpenting(){
        System.out.println("parent doing carpenting by hammer");
    }
}

class Child extends Parent{
    @Override
    void carpenting(){
        System.out.println("child doing carpent by modern tools & techniques");
    }

    void sleeping(){
        System.out.println("child is sleeping");
    }

}

public class aum {
    public static void main(String[] args) {
        // simple wala
        // Parent apne hi object se apna kaam kare
        Parent p=new Parent();
        p.carpenting(); /*void carpenting(){
                             System.out.println("parent doing carpenting by hammer");
                             }
                         */

        // ab aisa kuch karo ki Parent ke object se hum child wala kaam kar paye jo parent ne bhi kiya ho
        // now parent ko apne lap par child ko baithana padega
        Parent p1=new Child(); // LHS != RHS
        p1.carpenting();  /*
                             void carpenting(){
                               System.out.println("child doing carpent by modern tools & techniques");
                              }

                            */

       //  p1.sleeping();    ----->> ye error dega because, parent ne to ye kaam kabhi kiya hi nahi to nahi kar payega
    }
}
