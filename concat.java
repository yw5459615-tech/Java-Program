import java.util.Scanner;
public class concat{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);

        String first=new String("012");
        String second=new String("12");
        first.concat(second);
        System.out.println(first);
        System.out.println(first.concat(second));
    }
}