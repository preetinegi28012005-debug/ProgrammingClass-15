public class ArmstrongArray {
    public static void main(String[] args) {

        int arr[] = {153, 120, 370, 200, 371};

        for (int i = 0; i < arr.length; i++) {

            int num = arr[i];
            int temp = num;
            int sum = 0;

            while (temp > 0) {
                int r = temp % 10;
                sum = sum + r*r*r;
                temp = temp / 10;
            }

            if (sum == num) {
                System.out.println(num);
            }
        }
    }
}