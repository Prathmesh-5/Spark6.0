package T1;

class Number{
    int x;
    int y;
    Number(int x,int y){
        this.x=x;
        this.y=y;
    }
}

public class demo1 {
    static void ADDITION(Number n2){
        n2.x+=10;
        n2.y+=10;
    }
    public static void main(String[] args) {
        Number n1=new Number(4,8);
        System.out.println(n1.x+" "+n1.y);
        ADDITION(n1);
        System.out.println(n1.x+" "+n1.y);

    }

}
