class Animal{
    void jaanvar(){
        System.out.println("janvar hai saala");
    }
}
class Dog extends Animal{
  void sound(){
      System.out.println("Woof Woof!");
  }
}
public class overriding{
public static void main(String args[]){
    Dog d1= new Dog();
    d1.jaanvar();
    d1.sound();
}
}