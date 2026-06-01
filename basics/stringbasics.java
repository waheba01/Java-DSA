import java.util.Scanner;
public class stringbasics {
    public static void main(String[] args){
            Scanner sc=new Scanner(System.in);
            // String s1="waheba";
            // String s2=new String("Hello");
            // String s3=sc.next();//single word
            String s=sc.nextLine();//full sentence
            int len=s.length();
            s=s.toUpperCase();
            String s1=s.substring(1,3);
            char arr[]=s1.toCharArray();
            arr[arr.length-1]='z';
            System.out.println("length:"+s.length());
            System.out.println(s1);
           for(int i=0;i<len;i++){
            System.out.println(s.charAt(i)+" ");
           }
            sc.close();
    }
}
