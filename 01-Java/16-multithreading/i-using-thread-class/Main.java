// class MyThread extends Thread{
//     //
//     public void run(){ //starting point for thread
//         int i=0;
//         while(true){
//             System.out.println(i+" Hello");
//             i++;
//         }
//     }
// }

// public class Main{
//     public static void main(String[] args) {
//         //
//         MyThread th = new MyThread();
//         th.start();
//         int i=0;
//         while(true){
//             System.out.println(i+" world");
//             i++;
//         }   
//     }
// }

//using single class 
class Main extends Thread{
    //
    public void run(){
        int i =0;
        while(true){
            System.out.println(i+ " Hello");
            i++;
        }
    }

    //
    public static void main(String[] args) {
        Main t = new Main();
        t.start();
        int i =0;
        while(true){
            System.out.println(i+" world!");
            i++;
        }   
    }
}