import java.util.Scanner;
public class string{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        StringBuffer sb=new StringBuffer("MKCE");
        sb.append(" Known for a best engineering college");
        System.out.println(sb);
        sb.replace(0, 4, "MKCE");
        System.out.println(sb);
    }
}