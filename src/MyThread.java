package threads.src;

public class MyThread extends Thread{

    public MyThread() {
        super("MyThread");
    }

    public void run(){
        System.out.println("Thread is running: " + Thread.currentThread().getName());
    }
}
