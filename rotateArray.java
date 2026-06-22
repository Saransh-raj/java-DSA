// ROTATION OF ARRAY BY ONE STEP

import java.util.Scanner;
public class rotateArray{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the array size:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array element: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        int temp = arr[0];
        for(int i=1;i<n;i++){
            arr[i-1] = arr[i];
        }
        arr[n-1] = temp;

        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+ " ");
        }

        sc.close();
    }
}