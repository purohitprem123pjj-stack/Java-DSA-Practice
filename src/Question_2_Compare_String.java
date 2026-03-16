class oops{
    String string1="This is Atlanta1";
    String string2="This is Atlanata2";
    public void comp(){
        if(string1.length()==string2.length()){
            System.out.println("String1 & String 2 are Equal");
        }
        else if (string1.length()<string2.length()){
            System.out.println("String 1 is less than String 2");
        }
        else{
            System.out.println("String 1 ia greater than String 2");
        }
    }
}

public class Question_2_Compare_String {
    public static void main(String args[]){
    oops o= new oops();
    o.comp();
    }
}
