package T1.EncapsulationExample;

class Student{
    private int roll;
    private String name;

    Student(int roll,String name){
        this.roll=roll;
        this.name=name;
    }

    String getName(){
        return this.name;
    }
    int getRoll(){
        return this.roll;
    }

    void setName(String name){
        this.name=name;
    }
    void setRoll(int roll){
        this.roll=roll;
    }

}

public class demo {
    public static void main(String[] args) {
        Student s1=new Student(21,"Parrot");
        System.out.println("name = "+s1.getName());
        System.out.println("roll = "+s1.getRoll());

        s1.setName("Rabbit");
        s1.setRoll(43);
        System.out.println("name = "+s1.getName());
        System.out.println("roll = "+s1.getRoll());

    }
}
