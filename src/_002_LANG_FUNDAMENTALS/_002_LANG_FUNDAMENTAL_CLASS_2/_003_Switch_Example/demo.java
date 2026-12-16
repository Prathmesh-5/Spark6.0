package _002_LANG_FUNDAMENTALS._002_LANG_FUNDAMENTAL_CLASS_2._003_Switch_Example;

public class demo {
    public static void main(String[] args) {
        int day = 3;

        switch (day) {
            case (1): {
                System.out.println("it is day 1");
                break;
            }
            case(2):{
                System.out.println("it is day 2");
                break;
            }
            case(3):{
                System.out.println("it is day 3");
                break;
            }
            case(4):{
                System.out.println("it is day 4");
                break;
            }
            default:{
                System.out.println("enter valid day");
                break;
            }
        }

    }
}
