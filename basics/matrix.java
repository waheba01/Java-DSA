import java.util.Scanner;
public class matrix {
    public static void main(String[] args) {
     try{
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int m = sc.nextInt();
        int[][] memoryGrid = new int[n][m];
        // read matrix data
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                memoryGrid[i][j] = sc.nextInt();
            }
        }
        System.out.println("\n[SYSTEM] Booting fresh memory matrix...\n[SYSTEM] Inspecting populated sectors:\n");
        for (int i = 0; i < n; i++) {
            System.out.print("  Row " + i + " -> [ ");
            for (int j = 0; j < m; j++) {
                System.out.print(memoryGrid[i][j] + " "); 
            }
            System.out.println("]");
        }
        System.out.println("\n[STATUS] Data processing complete.Matrix successfully loaded.");
        sc.close();
    }catch(Exception e){
        System.err.println("file error: "+ e.getMessage());
    }
    }
}