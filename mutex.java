import java.util.concurrent.atomic.AtomicBoolean;

// public class mutex {
    
//     private AtomicBoolean locked = new AtomicBoolean(false);

//     public void lock(){

//        while(!locked.compareAndSet(false,true)){

//        }

//     }

//     public void unlock(){

//         locked.set(false);

//     }

// }

public class mutex {
    
    private boolean locked = false;

    public synchronized void lock() throws InterruptedException{

       while(locked){
            wait();
       }

    }

    public synchronized void  unlock(){

        locked = false;
        notify();

    }

}