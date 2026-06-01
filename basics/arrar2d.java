import java.util.Scanner;
public class arrar2d {
    public static void main(String[] args){
        // int arr[][]={{1,2,3},{4,5,6},{7,8,9}};
            Scanner sc=new Scanner (System.in);
            int n= sc.nextInt();//rows
            int m= sc.nextInt();//colomns
            int arr[][]=new int[n][m];
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    arr[i][j]=sc.nextInt();
                }
            }
            // arr[0][1]+=10;
            // arr[1][1]=20;
            for(int i=0;i<n;i++){
                for(int j=0;j<m;j++){
                    System.out.print(arr[i][j]+" ");
                }
                System.out.println();
            }
            sc.close();
    }
}
