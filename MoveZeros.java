import java.util.*;
public class MoveZeros {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Number : ");
        int n = sc.nextInt();
        int[] arr = new int[n];
		System.out.println("Enter the arr: ");
        for(int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int index = 0;

        // Place all non-zero elements first
        for(int i = 0; i < n; i++) {
            if(arr[i] != 0) {
                arr[index] = arr[i];
                index++;
            }
        }
        // Fill remaining positions with 0
        while(index < n) {
            arr[index] = 0;
            index++;
        }
		System.out.println("Result : ");
        for(int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}