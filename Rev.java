import java.util.*;

public class Rev {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        String A = sc.nextLine();
        A = A.toLowerCase();
        String rev = "";
        for (int i = A.length() - 1; i >= 0; i--) {
            rev = rev + A.charAt(i);
        }
        System.out.println(rev);
    }
}