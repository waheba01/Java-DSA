import java.util.Scanner;
public class input_output {
    public static void main(String[] args){
            Scanner sc=new Scanner (System.in);
            int a=sc.nextInt();
             int b=sc.nextInt();
             int c;
            if(a<=1000 && a>=-1000){
                c=a+b;
                System.out.println("Value of a:"+c);
            }else{
                System.out.println("No answer Babe!");
            }  
            sc.close();
            
    }
}

