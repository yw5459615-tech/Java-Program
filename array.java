import java.util.Scanner;
import java.util.Arrays;
public class array{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number:");
        int n=sc.nextInt();
        int[] arr=new int[n];
        System.out.println("Enter five elements:");
        for(int i=0;i<5;i++){
            arr[i]=sc.nextInt();

        }
        System.out.println(Arrays.toString(arr));
    }
}
