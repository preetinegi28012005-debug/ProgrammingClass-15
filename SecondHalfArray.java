public class SecondHalfArray {
    public static void main(String[] args) {

        int arr[] = {10, 60, 30, 90, 50, 10};

        for (int i = arr.length / 2; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}