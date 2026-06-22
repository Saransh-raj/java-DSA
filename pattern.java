import java.util.*;
public class pattern {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int row = sc.nextInt();
        int col = sc.nextInt();

        // square pattern or rectangle based on row and col provided by user
        for(int i=0;i<row;i++){
            for(int j=0;j<col;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // right angle triangle
        for(int i=0;i<=row;i++){
            for(int j=0;j<i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        System.out.println();

        // reverse of right angle triangle
        for(int i=row;i>=1;i--){
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // Hollow rectangle 
        for (int i = 1; i <= row; i++) {
            for (int j = 1; j <= col; j++) {
                if (i == 1 || i == row || j == 1 || j == col) {
                    System.out.print("* ");
                } else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
        
        sc.close();
    }
}    