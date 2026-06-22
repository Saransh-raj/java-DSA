// It work only on sorted array good for large data
import java.util.*;
public class binarySearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Emter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the array elements: ");
        for(int i=0 ; i<n ; i++){
            arr[i] = sc.nextInt();
        }

        
        int index = -1;
        int start = 0 , end = n-1;
        System.out.println("Enter target element:");
        int target = sc.nextInt();

        
        while(start <= end){
           int mid = (start + end) / 2;
           // comparision
           if(arr[mid]==target){
                index = mid;
                break;
           }
           if(arr[mid] > target){
               end = mid - 1;
        }else{
            start = mid+1;
           }
        }
        // for printing the statement and index value
        if(index != -1){
            System.out.println("Index found at : "+index);
        }else{
            System.out.println("Element not found");
        }

        sc.close();
    }
}