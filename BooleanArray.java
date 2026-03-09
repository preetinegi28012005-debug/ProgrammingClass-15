import java.util.Scanner;

public class BooleanArray {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        boolean arr[] = new boolean[26];

        System.out.println("Enter 26 boolean values (true/false):");

        for(int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextBoolean();
        }

        System.out.println("All boolean values:");

        for(int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}