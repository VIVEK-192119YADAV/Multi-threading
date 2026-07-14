import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;


class SquareTask implements Callable<Integer>{

    private int num;

    public SquareTask(int num){

        this.num = num;

    }
    
    @Override
    public Integer call() throws Exception{

        try {
            
            System.out.println("calc the square of " +  (num) + "using "  +  Thread.currentThread().getName());

            Thread.sleep(3000);

            System.out.println("calculated the square of " + num);

            Integer square =  num * num;

            return square;

        } catch (Exception e) {
            // TODO: handle exception

            e.printStackTrace();
            return -1;

        }

    }


}


public class callable_thread {
    public static void main(String[] args) throws Exception{

        ExecutorService executor = Executors.newFixedThreadPool(2);

        Future<Integer> f1 = executor.submit(new SquareTask(5));
        Future<Integer> f2 =  executor.submit(new SquareTask(10));

        System.out.println("do some other work");

        int res1 =  f1.get();
        int res2 = f2.get();

        System.out.println("Result 1: " + res1);
        System.out.println("Result 2: " + res2);

        executor.shutdown();

    }
}
