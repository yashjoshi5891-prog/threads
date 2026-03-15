package threads.src;

public class Main {
    public static void main(String[] args) {
        // Using Runnable interface
        RunnableClass runnableClass = new RunnableClass();
        Thread thread1 = new Thread(runnableClass, "RunnableThread");
        thread1.start();

        // Using Thread class
        MyThread myThread = new MyThread();
        myThread.start();

        // Using anonymous Runnable
        Runnable anonymousRunnable = new Runnable() {
            @Override
            public void run() {
                System.out.println("Thread is running: " + Thread.currentThread().getName());
            }
        };

        new Thread(anonymousRunnable, "AnonymousRunnable").start();

        // Using lambda expression
        Runnable lambdaRunnable = () -> System.out.println("Thread is running: " + Thread.currentThread().getName());
        new Thread(lambdaRunnable, "LambdaRunnable").start();
    }
}
