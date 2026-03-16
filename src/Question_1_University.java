class Department{
    String name;
    String HOD;
    int no_of_faculty;
    void displayinfo(){
        System.out.println("The name of the Department is :"+name);
        System.out.println("The name of the HOD is :"+HOD);
        System.out.println("The number of Faculty members in department are :"+no_of_faculty);

    }
}
public class Question_1_University {
    public static void main (String args[]){
       Department ecs = new Department();
       ecs.name="Electronics & Computer Science";
       ecs.HOD="Vishal Rathee";
       ecs.no_of_faculty=24;
       ecs.displayinfo();
    }
}
