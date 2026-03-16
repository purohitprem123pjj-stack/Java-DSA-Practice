class prem extends Thread{
    public void run(){
        System.out.println("Thread is running ");
    }
}
public class Runstart {
    public static void main(String args[]){
        prem t0= new prem();
        t0.start();
    }
}
