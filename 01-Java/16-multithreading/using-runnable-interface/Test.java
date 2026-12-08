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
        MyThread mt = new MyThread(); //not a thread, its just implementing
        Thread th = new Thread(mt); //obj                                                        th is like horse and mt is like cart attached to it
        th.start();
        
        int i =0;
        while(true){
            System.out.println(i+" world!");
            i++;
        }
    }
}