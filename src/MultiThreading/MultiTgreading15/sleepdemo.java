package MultiThreading.MultiTgreading15;

class MyThread1 extends Thread{
    @Override
    public void run(){
        for(int i=0;i<=7;i++){
            System.out.println("thraed running = "+i);
            try{
                Thread.sleep(3000,700);
                System.out.println("thread is sleep for 3.7 second");
            }
            catch(InterruptedException e){
                throw new RuntimeException(e);
            }
        }
    }
}

public class sleepdemo {
    public static void main(String[] args) {
        MyThread1 t1=new MyThread1();
        t1.start();
        System.out.println("i am run by main thread");
    }
}
