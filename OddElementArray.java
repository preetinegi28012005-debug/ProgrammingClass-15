public class OddElementArray {
    public static void main(String[] args) {

        int arr[] = {10, 15, 22, 33, 41, 51};

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                System.out.println(arr[i]);
            }
        }
    }
}