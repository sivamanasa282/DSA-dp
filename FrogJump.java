import java.util.*;

public class FrogJump {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] input = sc.nextLine().split(" ");
        int n = input.length;

        int[] h = new int[n];
        for (int i = 0; i < n; i++) {
            h[i] = Integer.parseInt(input[i]);
        }

        int[] dp = new int[n];
        dp[0] = 0;

        for (int i = 1; i < n; i++) {
            int one = dp[i - 1] + Math.abs(h[i] - h[i - 1]);

            if (i > 1) {
                int two = dp[i - 2] + Math.abs(h[i] - h[i - 2]);
                dp[i] = Math.min(one, two);
            } else {
                dp[i] = one;
            }
        }

        System.out.println(dp[n - 1]);
    }
}