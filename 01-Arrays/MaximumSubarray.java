import java.util.*;
public class MaximumSubarray{
    public static int maxSubar(int arr[]) {
        int maxSub=arr[0];
        for (int i = 0; i < arr.length; i++) {
            int currentSub=0;
            for (int j = i; j < arr.length; j++) {
                currentSub+=arr[j];
                maxSub=Math.max(maxSub,currentSub);
            }
        }
        return maxSub;
    }
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();
      }
    System.out.println(maxSubar(arr));
     }
  }