import java.util.Scanner;
public class arraybasics {
    public static void main(String[] args){
        // int arr[]={1,2,3,4,5};
            Scanner sc=new Scanner (System.in);
            int n= sc.nextInt();
            int arr[]=new int[n];
            int i;
            for( i=0;i<n;i++){
                arr[i]=sc.nextInt();
            }
            arr[0]+=10;
            arr[1]=20;
            for( i=0;i<n;i++){
                System.out.println(arr[i]+" ");
            }
            sc.close();
            
    }
}