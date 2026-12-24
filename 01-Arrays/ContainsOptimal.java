import java.util.*;
public class ContainsOptimal{
    public static boolean containsDuplicate(int arr[]) {
    HashSet<Integer> set =new HashSet<>();
    for(int ar:arr){
        if(set.contains(ar)){
            return true;
        }
        set.add(ar);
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