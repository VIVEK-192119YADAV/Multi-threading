import java.util.concurrent.atomic.AtomicInteger;

import javax.swing.event.InternalFrameAdapter;

class CounterSync{

    private Integer counter ;

    public CounterSync(){

        counter = 0;

    }
    //without synchronized threads will overwrite each other and we will get wrong cnt
    public  synchronized  void increment(){

        counter++;

    }

    public Integer get(){

        return counter;
    }

}

class Counter{

    private AtomicInteger count = new AtomicInteger(0);

    public void Counter(){

    }

    public void increment(){
        Integer cur , next;
        do{

            cur = count.get();
             next = cur + 1;

        }while(!count.compareAndSet(cur, next));
        
    }

    public Integer get(){

        return count.get();

    }

}


public class thread_safety {
    public static void main(String[] args) throws Exception{

        //CounterSync cnt1 = new CounterSync();
        Counter cnt1 = new Counter();

        Runnable r1 = ()->{

            for(int i = 0 ; i < 1000 ; i++){

                cnt1.increment();

            }

        };

        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r1);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("final cnt : " + cnt1.get());

    }
    
}
