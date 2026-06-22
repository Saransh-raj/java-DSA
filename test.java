public class test {

    // printing array method
    static void printArray(int[] arr){
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]+" ");
        }
    }

    // bubble sort method 
    static void bubbleSort(int[] arr){
        for(int i=0;i<arr.length-1;i++){

            int didSwap = 0;

            for(int j=0;j<arr.length-i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = 1;
                }
            }
            if(didSwap == 0){
                break;
            }
        }
    }

    // insertion sort method
    public static void InsertionSort(int[] arr){
        int n = arr.length;
        for(int i=1;i<n;i++){
            int curr = arr[i];
            int prev = i-1;
            while(prev >= 0 && arr[prev] > curr){
                arr[prev+1] = arr[prev];
                prev--;
            }
            arr[prev+1]=curr;
        }
    }

    // two sum method
    static void TwoSum(int[] arr,int target){
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i]+arr[j] == target){
                    System.out.println(arr[i]+", "+arr[j]);
                }
            }
        }
    }

    // duplicate find method
    static void duplicateFind(int[] arr){

        boolean found = false;
        for(int i=0;i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){
                if(arr[i] == arr[j]){
                    System.out.println("Duplicate element: " + arr[i]);
                    found = true;
                    break;
                }
            }
        }
        if(!found){
            System.out.println("No duplicate elements");
        }
    }
    
    // selection sort method
    public static void selectionSort(int[] arr){
        int n = arr.length;
        for(int i=0;i<n-1;i++){
            // find the minimum element in unsorted part of array
            int min_index = i;
            for(int j = i+1;j<n;j++){
                if(arr[j]<arr[min_index]){
                    min_index = j;
                }
            }
            // swap current element and minimum element
            int temp = arr[i];
            arr[i] = arr[min_index];
            arr[min_index] = temp;
        }
    }

    public static void main(String[] args) {
        // array taken :-
        int[] arr = {23,42,4,67,25,9,10,4,25};

        bubbleSort(arr); // calling bubble sort
        printArray(arr); // calling printing array method

        System.out.println(); // for printing the new line

        TwoSum(arr, 19); // calling the TwoSum method
        System.out.println(); // for printing the next line code

        duplicateFind(arr);

        System.out.println();

        selectionSort(arr);
        printArray(arr);

        System.out.println();
        
        InsertionSort(arr);
        printArray(arr);
    }
}