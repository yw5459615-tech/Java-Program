import java.util.Scanner;
class parent{
    void display(){
        System.out.println("this is parent class");
    }
}
class child extends parent{
    void display(){
        System.out.println("this is child class");
    }
}
public class inheritence{
    public static void main(String[] args){
        child c=new child();
        c.display();
    }
}  