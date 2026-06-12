import java.util.Scanner;
abstract class parent{
    abstract void display();
}
class child extends parent{
    void display(){
        System.out.println("this is child class");
    }
}  
public class abstract{
    public static void main(String[] args){
        child c=new child();
        c.display();
    }
}