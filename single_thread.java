
import java.util.*;

class Task{

    private String name;

    public Task(String name){

        this.name = name;

    }

    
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

class MainSingleThreaded{

    public static void main(String[] args){

        long start = System.currentTimeMillis();

        Task t1 = new Task("task 1");
        Task t2 = new Task("task 2");

        t1.run();
        t2.run();

        long end = System.currentTimeMillis();
        System.out.print(
            "work completed at time " 
        );
        System.out.println(end-start);

    }

}