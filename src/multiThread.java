import java.sql.SQLOutput;

class prem1 extends Thread {
    public void run() {
        System.out.println("Prem is writing a code");
    }
}
class prem2 extends Thread{
    public void run(){
        System.out.println("Prem is watching anime");
    }
}

class prem3 extends Thread{
    public void run(){
        System.out.println("Multi Thread is working ");
    }
}
public class multiThread {
    public static void main(String args[]){
        prem1 p1 = new prem1();
        p1.start();
        prem2 p2 = new prem2();
        p2.start();
        prem3 p3 = new prem3();
        p3.start();
        p3.setPriority(10);
    }
}
