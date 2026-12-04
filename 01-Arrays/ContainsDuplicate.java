import java.util.*;
public class ContainsDuplicate{
    public static boolean containsDuplicate(int arr[]) {
        HashMap<Integer,Integer> hm=new HashMap<Integer,Integer>();
        for (int i = 0; i < arr.length ; i++) {
            if(hm.containsKey(arr[i])){
                return true;
            }else{
                hm.put(arr[i],i);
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