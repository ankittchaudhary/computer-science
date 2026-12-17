class MyTaskk implements Runnable{
    @Override
    public void run(){
        int count=1;
        while(true){
            System.out.println("My Task"+ count++);
        }
    }
}

public class Yeild{
    public static void main(String[] args) {
        //Yeild sends hint to thread scheduler that current thread is willing to yield/pause its current use of a processor so 
        // other thread (same or higher priority) can run.

        Thread t = new Thread(new MyTaskk());
        t.start();

        int i=0;
        while(true){
            System.out.println("Main"+ i++);
            Thread.yield(); //hint the scheduler that pause current thread and allow other threads to execute , so t will get more chance to execute.
        }

    }
}