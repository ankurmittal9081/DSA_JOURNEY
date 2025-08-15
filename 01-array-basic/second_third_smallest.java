import java.util.Scanner;

public class second_third_smallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter a element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        int min=arr[0];
        for(int i:arr){
            if(i<min){
                min=i;
            }
        }
        System.out.println(min);
        
        int s_min=Integer.MAX_VALUE;
        for(int i:arr){
            if(i!=min && i<s_min){
                s_min=Math.min(s_min,i);
            }
        }
        System.out.println(s_min);

        int t_min=Integer.MAX_VALUE;
        for(int i:arr){
            if(i!=min && i !=s_min && i<t_min){
                t_min=i;
            }
        }
        System.out.println(t_min);
    }
}
