//
class MyTask implements Runnable{
    @Override
    public void run(){
        int counter =1;
        
        while(true){
            System.out.println(counter++);
            try{
                Thread.sleep(1000); //sleep directly as it static , millisecond
            } catch(InterruptedException e){
                System.out.println(e);
            }
            
        }
    }
}

public class ThreadMethods {

    // main thread
    public static void main(String[] args) {
        // thead methods: constructor, start(), run(), sleep(), join(), interrupt(), isAlive(), setPriority(), getPriority()

        
        //Thread th = new Thread(new MyTask(), "My Thread"); //ruunable object, naming the thread
        MyTask task = new MyTask(); //runnable obj
        Thread t1 = new Thread(task, "my thread"); //task is runnable object, "my thread" is name assigned
        
        t1.start(); //upon calling this new thread executes the run() method of supplied runnable object

        //
        System.out.println(t1.threadId()); //getId() is deprecated
        System.out.println(t1.getName()); //thread name
        System.out.println(t1.getPriority()); //Deault is 5, range is 1-10
        System.out.println(t1.getState()); //RUNNABLE its infinite loo[] but if only 1 statement were there it might be TERMINATED
        System.out.println(t1.isAlive()); //true

         //states of thread
        Thread t3 = new Thread();
        System.out.println(t3.getState()); //NEW, as we havent called start() method 

        //java executes main method on a thread called main thread, so state of main thread?
        Thread t2 = Thread.currentThread();  //Thread is a class and currentThread is static method so directly callable //returns reference of thread currently executing code
        //System.out.println(t2.getName()); //main

        //t2.start(); //gives "java.lang.IllegalThreadStateException" because it already started by JVM when we run program
        System.out.println(t2.getState()); //t2 is RUNNABLE, as it was running
        System.out.println(t2.getPriority()); //5

        //priority of thread, getPriority(), setPriority()
        //t1.setPriority(10); //or MAX_PRIORITY
        //System.out.println(t1.getPriority()); //10

        //interruping the thread
        t1.interrupt(); //causes exception as it was sleeping it was interrupted by main thread and wake it up



        //more on thread
        //Thread t2 = new Thread(()-> System.out.println("Hello!"), "My Thread 2"); //using lambda, providing task directly
        //t2.start();

    }
}
