class MyThread implements Runnable{
    //must override the one and only method that is run
    public void run(){
        int i =0;
        while(true){
            System.out.println(i+" hello");
            i++;
        }
    }
}

public class Test{
    public static void main(String[] args) {
        // multithreading using runnable interface
        MyThread mt = new MyThread();
        Thread th = new Thread(mt);
        th.start();
        
        int i =0;
        while(true){
            System.out.println(i+" world!");
            i++;
        }
    }
}