import java.util.Scanner;
public class fibonaci{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();

        int i=0;
        int a=0,b=1;
        
        while(i<=n){
            System.out.print(a+" ");
            int next=a+b;
            a=b;
            b=next;
            i++;
        }
        sc.close();
    }
}