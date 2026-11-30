import java.util.*;
public class PascalsTriangle{
    public static long pascalsTriangle(int n,int r) {
        long res=1;
        for (int i = 0; i < r ; i++) {
            res=res*(n-i)/(i+1);

        }
        return res;
    }
public static void main(String[] args){
Scanner sc = new Scanner(System.in);
int n = sc.nextInt();
int r=sc.nextInt();
    System.out.println(pascalsTriangle(n,r));
    sc.close();
     }
  }