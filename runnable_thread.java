import java.lang.Runnable;
import java.lang.Thread;


class Task implements Runnable{

    private String name;

    public Task(String name){

        this.name = name;

    }

    @Override
    public void run(){
        
        try {
            
            System.out.println(name + "started" + Thread.currentThread().getName());

        Thread.sleep(3000);

        System.out.println(name + "completed");

        } catch (Exception e) {
           Thread.getAllStackTraces();

    }
}
}

public class runnable_thread {
    
    public static void main(String args[]){

        long start = System.currentTimeMillis();

        Thread t1 = new Thread(new Task("task 1"));
        Thread t2 = new Thread(new Task("task 2"));

        t1.start();
        t2.start();

        try {
            
            t1.join();
            t2.join();
        } catch (Exception e) {
            // TODO: handle exception
        }

        long end = System.currentTimeMillis();

        System.out.print("task ended after " + (end - start));
    }

}
