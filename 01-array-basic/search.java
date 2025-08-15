import java.util.Scanner;

public class search {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Size of Array: ");
        int n = sc.nextInt();
        int arr[] = new int[n];
        System.out.print("Enter a element: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter Target: ");
        int target=sc.nextInt();
        int ans=-1;

        boolean flag=false;
        for(int i=0;i<n;i++){
            if(arr[i]==target){
                flag=true;
                ans=i;
                break;
            }
        }

        if(flag){

            System.out.println("Element found at index: "+ans);
        }
        else{
            System.out.println("Element not found");
        }
    }
}
