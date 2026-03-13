import java.util.Scanner;

public class HighestMarks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        System.out.print("Enter number of students: ");
        n = sc.nextInt();
        int[] marks = new int[n];
        System.out.println("Enter marks:");
        for (int i = 0; i < n; i++) {
            marks[i] = sc.nextInt();
        }
        int max = marks[0];
        for (int i = 1; i < n; i++) {
            if (marks[i] > max) {
                max = marks[i];
            }
        }
        System.out.println("Highest marks = " + max);
    }
}