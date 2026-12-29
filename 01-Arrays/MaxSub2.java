import java.util.*;
public class MaxSub2 {
    public static int maxSub(int arr[]) {
        int sum=0;
        int maxSum=arr[0];
        for (int i = 0; i < arr.length; i++) {
            sum+=arr[i];
            if(sum>maxSum){
                maxSum=sum;
            }
            if(sum<0){
                sum=0;
            }
        }
        return maxSum;
    }
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();
}
    System.out.println(maxSub(arr));
     }
  }