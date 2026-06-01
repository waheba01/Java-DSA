import java.util.Scanner;
public class jobeligible {
    public static void main(String[] args){
            Scanner sc=new Scanner (System.in);
            int age=sc.nextInt();
            if(age>57){
                System.out.println("Retirement time babe!");
            }
            else if(age>=55){
              System.out.println("Eligible for job, but retirement soon babe!");
            }
            else if(age>=18){
              System.out.println("Eligible for job babe!");
            }
            else if(age<18 && age>0){
              System.out.println("Not Eligible for job babe!");
            }
            else{
              System.out.println("Enter correct age!!");
            }
           
            sc.close();
            
    }
}

