import java.util.Scanner;
public class data_types {
    public static void main(String[] args){
            Scanner sc=new Scanner (System.in);
            int age=sc.nextInt();
            double height=sc.nextDouble();
            char grade=sc.next().charAt(0);
            Boolean passed=sc.nextBoolean();
    
                System.out.println("Age:"+age);
                System.out.println("height:"+height);
                System.out.println("grade:"+grade);
                System.out.println("passed:"+passed);
         
            sc.close();
            
    }
}

