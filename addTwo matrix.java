import java.util.Scanner;

public class airOp {
    static void printMatrix(int[][] matrix){
        for(int i=0;i<matrix.length;i++){
            for(int j=0;j<matrix[i].length;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println();
        }
    }
    static void add(int[][] arr1,int r1,int c1,int[][] arr2,int r2,int c2) {
        if (r1 != r2 || c1 != c2) {
            System.out.println("wrong input");
            return;
        }
        int[][] sum = new int[r1][c1];
        for(int i=0;i<r1;i++){
            for(int j=0;j<c1;j++){
                sum[i][j]=arr1[i][j]+arr2[i][j];
            }
        }
        printMatrix(sum);
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("enter row and column of first matrix");
        int r1= sc.nextInt();
        int c1= sc.nextInt();
        int[][] arr1=new int[r1][c1];
        int matx1elm= (r1*c1);
        System.out.println("enter" +matx1elm+"elements");
        for(int i=0;i< r1;i++){
            for(int j=0;j< c1;j++){
                arr1[i][j]=sc.nextInt();
            }
        }
        System.out.println("enter row and column of 2nd arr");
        int r2= sc.nextInt();
        int c2= sc.nextInt();
        int[][] arr2=new int[r2][c2];
        int matx2elm= (r2*c2);
        System.out.println("enter" +matx2elm+"elements");
        for(int i=0;i< r2;i++){
            for(int j=0;j< c2;j++){
                arr2[i][j]=sc.nextInt();
            }
        }
        System.out.println("matrix1");
        printMatrix(arr1);
        System.out.println("matrix2");
        printMatrix(arr2);
        add(arr1,r1,c1,arr2,r2,c2);
    }
}
