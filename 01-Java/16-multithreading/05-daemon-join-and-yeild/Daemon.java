class MyTask implements Runnable{
    public void run(){
        int counter = 0;
        while(true){
            System.out.println(counter++);
        }
    }
}

public class Daemon {
    public static void main(String[] args) {

        //Daemon is a background thread of low priority. 
        // Daemon threads are dependent threads

        Thread t1 = new Thread(new MyTask()); //new MyTask() is runnable object

        //
        t1.setDaemon(true); //added after line 22-23 explaination
        t1.start(); // thread start

        //but here main thread statements end, so main thread must be terminated? if terminated why does that infinite loops keeps working
        // its means main thread is waiting for t1 to end, so if we set t1 daemon before start it will terminated as soon main thread terminated

        //added after line 19
        //so after setting t1 as daemon by sleeping the main thread we can see t1 works while it not terminated
        //making main thread sleep
        try{
            Thread.sleep(100); // 100 ms
        } catch(Exception e){
            System.out.println(e);
        }
    }
}
