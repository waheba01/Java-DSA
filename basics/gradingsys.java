import java.util.Scanner;
public class gradingsys {
    public static void main(String[] args){
            Scanner sc=new Scanner (System.in);
            int marks=sc.nextInt();
        if(marks>100 || marks<0){
            System.out.println("plaese Enter valid marks babe!");
        }
            else if(marks>=80){
              System.out.println("grade: A");
            }
            else if(marks>=60){
              System.out.println("grade: B");
            }
            else if(marks>=50){
              System.out.println("grade: C");
            }
            else if(marks>=45){
              System.out.println("grade: D");
            }
            else if(marks>=25){
              System.out.println("grade: E");
            }
            else if(marks>=0){
              System.out.println("grade: F");
            }
            sc.close();
            
    }
}

