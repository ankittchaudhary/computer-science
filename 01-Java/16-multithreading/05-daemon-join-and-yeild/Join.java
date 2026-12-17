class MyTask1 implements Runnable{
    public void run(){
        //task 1: counting from 1 to 100
        for(int i=1; i<=100; i++){
            System.out.println(i);
        }
    }
}

public class Join {
    public static void main(String[] args) {
        //Join
        //if we make a thread t1 join another thread t2, t1 waits t2 to finish
        Thread t1 = new Thread(new MyTask1());
        t1.setDaemon(true); //means its dependent on main thread, as soon main ends it should be terminated
        t1.start();
        
        //let provide ref t2 to main thread
        Thread t2 = Thread.currentThread();
        
        //join
        try{
            t2.join(); //join , now contradicting line 15, t2 means main thread will now wait t1 to finish, if we do not perform join, and t1 remains daemon it will get terminated with main thread
        } catch(Exception e){}

    }
}
