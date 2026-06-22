import java.util.*;
public class searchInMountainArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of mountain array:");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter element of mountain array:");
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }

        int low = 1 , high = arr.length-2;
        while (low <= high) {
            int mid = (low+high)/2;

            if(arr[mid]>arr[mid-1] && arr[mid]>arr[mid+1]){
                System.out.println(arr[mid]);
                break;
            }

            else if(arr[mid]>arr[mid-1] && arr[mid] < arr[mid+1]) low = mid + 1;

            else high = mid - 1;
        }
        
        sc.close();
    }
}
