import java.util.Scanner;
public class Array {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        System.out.print("Enter the element of the array: ");
        // for taking the input of the array
        for(int i=0;i<n;i++){
            arr[i] = sc.nextInt();
        }
        
        System.out.print("Array element is : ");
        // for printing the element of the array
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        System.out.print("Reverse of the array: ");
        // for printing reverse of the array element
        for(int i=n-1;i>=0;i--){
            System.out.print(arr[i]+" ");
        }
        System.out.println();

        // for printing the sum of the element present into the array
        int sum = 0;
        for(int i=0;i<arr.length;i++){
            sum = sum + arr[i];
        }
        System.out.println("Sum of the element: "+sum);

        // for printing the product of the array element
        int product = 1;
        for(int i=0;i<arr.length;i++){
            product = product * arr[i];
        }
        System.out.println("Product of the element: "+product);

        // printing the maximum number in the array
        int max = arr[0]; // we can also use max = Integer.MIN_VALUE; it store the -infinity into max and compare to all element of array
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max)
                max = arr[i];
        }
        System.out.println("Maximum element of the array is: "+max);

        // printing the minimum of the array element
        int min = arr[0];
        for (int i = 0; i < arr.length; i++) {
            if(arr[i]<min)
                min = arr[i];
        }
        System.out.println("Minimum element in array is: "+min);


        // for print the second largest element from the array
        int maximum = arr[0];
        int secondMax = arr[0];

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > maximum) {
                secondMax = maximum;   // old maximum becomes second max
                maximum = arr[i];      // update maximum
            } 
            else if (arr[i] > secondMax && arr[i] != maximum) {
                secondMax = arr[i];
            }
        }
        System.out.println("Second largest is: "+secondMax);

        // for each loop (used to traverse data structure)
        for (int i : arr) {
            System.out.print(i+ " "); // print the array element
        }
        System.out.println();

        // segregate 0s and 1s Question
        System.out.println("Enter new array size");
        int x = sc.nextInt(); 
        int[] brr = new int[x];
        System.out.println("Enter array element in 0s and 1s form");
        
        for(int i=0;i<x;i++){
            brr[i] = sc.nextInt();
        }

        int NumberOfOnce = 0;
        int NumberOfZeros = 0;

        for(int i=0;i<x;i++){
            if(brr[i] == 1) NumberOfOnce++;
            else NumberOfZeros++;
        }

        System.out.println("number of 1s "+NumberOfOnce+" number of 0s "+NumberOfZeros);

        // for storing 0s and 1s in order
        for(int i=0;i<NumberOfZeros;i++){
            brr[i] = 0;
        }
        for(int i=NumberOfZeros;i<x;i++){
            brr[i] = 1;
        }

        // for printing the final array
        for(int i=0;i<x;i++){
            System.out.print(brr[i]+" ");
        }

        sc.close();
    }
}