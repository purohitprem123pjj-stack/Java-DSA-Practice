class myThread extends Thread {
    public void run(){
        System.out.println("thread is running");
    }
}
public class test1 {
    public static void main(String args[]){
        myThread t0 =new myThread();
        t0.start();

    }
}
