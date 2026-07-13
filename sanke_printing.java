import java.util.Scanner;
public class sanke_printing {
    public static void main(String[] args) {
    Scanner sc=new Scanner(System.in);
        System.out.print("Enter The Number of Rows :");
        int n=sc.nextInt();
         System.out.print("Enter The Number of columns :");
        int m=sc.nextInt();
        int[][] arr=new int[n][m];
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print("Enter The "+(i+1)+" row ans "+(j+1)+" column element :");
                arr[i][j]=sc.nextInt();
            }
        }
        System.out.println("The Array is ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr[0].length;j++){
                System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("The Snak Array is");
        for(int  i=0;i<arr.length;i++){
            if(i%2==0){
                for(int j=0;j<arr[0].length;j++){
                    System.out.print(arr[i][j]+" ");
                }
            }
            else{
                for(int j=arr[0].length-1;j>=0;j--){
                    System.out.print(arr[i][j]+" ");
                }
            }
            System.out.println();
        }   
    }
}
