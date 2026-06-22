import java.util.*;

public class ArrayRotateByK {
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k = k % n;

        int[] arr = new int[n];
        int j = 0;

        // copy last k elements
        for (int i = n - k; i < n; i++) {
            arr[j++] = nums[i];
        }

        // copy remaining elements
        for (int i = 0; i < n - k; i++) {
            arr[j++] = nums[i];
        }

        // copy back to original array
        for (int i = 0; i < n; i++) {
            nums[i] = arr[i];
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();

        int[] nums = new int[n];

        System.out.println("Enter array elements:");
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        System.out.print("Enter k: ");
        int k = sc.nextInt();

        ArrayRotateByK sol = new ArrayRotateByK();
        sol.rotate(nums, k);

        System.out.println("Rotated Array:");
        for (int num : nums) {
            System.out.print(num + " ");
        }

        sc.close();
    }
}
