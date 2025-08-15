import java.util.Scanner;

public class second_third_largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter a element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        //first Max
        int max=-1;
        for(int i:arr){
            if(i>max){
                max=i;
            }
        }


        //Second Max
        int s_max=-1;
        for(int i:arr){
            if(i!=max && i>s_max){
                s_max=Math.max(s_max,i);
            }
        }

        //Third Max
        int t_max=-1;
        for(int i:arr){
            if(i!=max && i!=s_max && i>t_max){
                t_max=i;
            }
        }

        System.out.println(max);
        System.out.println(s_max);
        System.out.println(t_max);
    }
}
