import java.util.*;
 
public class Main {
 
    static void solve(Scanner sc) {
        int n = sc.nextInt();
 
        int[] a = new int[n];
 
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
 
        boolean[] present = new boolean[101];
 
        for (int x : a) {
            present[x] = true;
        }
 
        int ans = 0;
 
        for (int i = n - 1; i >= 0; i--) {
            boolean canErase = false;
 
            for (int j = 0; j < n; j++) {
                for (int k = j; k < n; k++) {
 
                    if (a[j] + a[k] == a[i] &&
                        present[a[j]] && present[a[k]]) {
 
                        canErase = true;
                        break;
                    }
                }
 
                if (canErase) break;
            }
 
            if (canErase) {
                present[a[i]] = false;
                ans++;
            }
        }
 
        System.out.println(ans);
    }
 
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
 
        int t = sc.nextInt();
 
        while (t-- > 0) {
            solve(sc);
        }
 
        sc.close();
    }
}