import java.util.Scanner;
public class Answer{
    public static void main (String[] args){
        Scanner obj = new Scanner(System.in);
        int a = obj.nextInt();
        for(int i=1;i<11;i++){
            int b=a*i;
            System.out.println(a+" x "+i+" = "+b);
        }
    }
}
