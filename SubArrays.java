// subarrays :- a continuous part of array
import java.util.*;
public class SubArrays {

    public static void printSubarrays(int arr[]){
        int totalSubarray = 0;
        for(int i = 0;i<arr.length;i++){
            int start = i;
            for(int j=i;j<arr.length;j++){
                int end = j;
                for(int k = start;k<=end;k++){
                    System.out.print(arr[k]+ " "); // printitng subarrays
                }
                totalSubarray++;
                System.out.println();
            }
            System.out.println();
        }
        System.out.println("Total subarrays: "+totalSubarray);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Emter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for(int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }

        printSubarrays(arr); // printSubarrays function calling

        sc.close();
    }
}