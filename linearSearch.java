import java.util.Scanner;

public class linearSearch {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the array size:");
        int n = sc.nextInt();

        int[] arr = new int[n];

        System.out.println("Enter the array element: ");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }

        //boolean flag = false;
        int index = -1; // for printing the index number use this line 

        System.out.println("Enter the target element : ");
        int target = sc.nextInt();

        for(int i=0;i<n;i++){
            if(arr[i] == target){
                index = i;
                break;
            }
        }

        if(index != -1){
            System.out.println("Present at index : "+index);
        }else{
            System.out.println("Element not found !");
        }

        sc.close();
    }
}