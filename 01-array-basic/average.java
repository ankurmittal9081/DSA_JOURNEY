import java.util.Scanner;

public class average {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter a element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        float sum=0;
        for(int i:arr){
            sum += i;
        }

        float average=sum/n;
        

        System.out.println(average);
    }
}
