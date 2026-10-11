
import java.util.Scanner;

public class ARobotOddMoves {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        while (t-- > 0) {
            int a = sc.nextInt();
            int b = sc.nextInt();

            int ans;

            if (a == 0) {
                if (b == 0) {
                    ans = 0;
                } else if (b == 1) {
                    ans = 1;
                } else {
                    ans = -1;
                }
            } else {
                ans = a;

                if (b == 0 || b > a) {
                    ans = a + 1;
                }
            }

            System.out.println(ans);
        }

        sc.close();
    }
}
