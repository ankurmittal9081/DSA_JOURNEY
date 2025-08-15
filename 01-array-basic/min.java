import java.util.Scanner;

public class min {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter a element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // int min = Integer.MAX_VALUE;
        int min=arr[0];
        for (int i = 0; i < n; i++) {
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        System.out.println(min);
    }
}