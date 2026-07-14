import java.util.*;

class Task extends Thread{

    private String name;

    public Task(String name){

        this.name = name;

    }

    @Override
    public void run(){

        try {
            System.out.println(name + "started");

            Thread.sleep(3000);

            System.out.println(name + "ended");
        
        } catch (Exception e) {
            // TODO: handle exception
        }

    }
}

class MainMultiThreaded{

    public static void main(String[] args){

        long start = System.currentTimeMillis();

        Task t1 = new Task("task 1");
        Task t2 = new Task("task 2");

        t1.start();
        t2.start();

        try {
            t1.join();
            t2.join();
        } catch (Exception e) {
            // TODO: handle exception
        }
        long end = System.currentTimeMillis();
        System.out.print(
            "work completed at time " 
        );
        System.out.println(end-start);

    }

}