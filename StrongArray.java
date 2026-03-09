public class StrongArray {
    public static void main(String[] args) {

        int arr[] = {145, 123, 2, 405};

        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];
            int temp = num;
            int sum = 0;

            while (temp > 0) {
                int r = temp % 10;

                int fact = 1;
                for (int j = 1; j <= r; j++) {
                    fact = fact * j;
                }

                sum = sum + fact;
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}