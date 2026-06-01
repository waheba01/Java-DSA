import java.util.Scanner;
public class loops {
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
           for (int i=0;i<=25;i+=5){
            System.out.println("Hi "+i);
           }
           System.out.println();

           int i=2;
           do{
                System.out.println("HI "+i);
                i++;
           }while(i<=1);
           System.out.println(i);
            sc.close();
    }
}
