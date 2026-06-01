//java is strictly pass by value
import java.util.Scanner;
public class functions {
    public static int square(int n){//func with arg and retuen val
        return n*n;
    }
    public static void change(int x){  //pass by val
        x=100;
    }
    public static void change(int arr[]){  //pass by val
        arr[0]=1000;
    }
    public static int maxx(int x,int n){
        if(x>n) return x;
        else return n;
    }
    public static void main(String[] args){
            int arr[]={1,2,3};
            change(arr);
            System.out.println("change val of arr[0]: "+arr[0]);
            Scanner sc=new Scanner(System.in);
            int x=sc.nextInt();
            change(x);     
            System.out.println("new x: "+x);
            int n=sc.nextInt();
            System.out.println("square of "+n +": "+ square(n));
            System.out.println("after pass by ref val of x: "+n);
            int max=maxx(x,n);
            System.out.println("max of "+x+" "+n+": "+max);
            sc.close();
    }
}
