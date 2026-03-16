public class getsetmethod {
    public static void main(String args []){
        System.out.println("code is running ");
        System.out.println(Thread.currentThread().getName());
        Thread.currentThread().setName("Prem");
        System.out.println("New Thread Name:"+Thread.currentThread().getName());
    }
}
