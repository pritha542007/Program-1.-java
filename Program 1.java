import java.util.Scanner;

public class ExtractString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        // Input starting and ending index
        System.out.print("Enter starting index: ");
        int start = sc.nextInt();

        System.out.print("Enter ending index: ");
        int end = sc.nextInt();

        // Extract substring
        String extracted = str.substring(start, end);

        // Print extracted string
        System.out.println("Extracted string: " + extracted);

        sc.close();
    }
}
