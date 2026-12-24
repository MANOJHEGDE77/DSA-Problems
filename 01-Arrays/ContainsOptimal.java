import java.util.*;
public class ContainsOptimal{
    public static boolean containsDuplicate(int arr[]) {
    HashSet<Integer> set =new HashSet<>();
    for(int nums:arr){
        if(!set.add(nums)){
            return true;
        }
    }
    return false;
    }
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int[] arr = new int[n];
for (int i = 0; i < n; i++) {
    arr[i] = sc.nextInt();
      }
    System.out.println(containsDuplicate(arr));
     }
  }



