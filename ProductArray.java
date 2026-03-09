public class ProductArray {
    public static void main(String[] args) {

        int arr[] = {2, 4, 7, 1, 2};
        int prod = 1;

        for (int i = 0; i < arr.length; i++) {
            prod = prod*arr[i];
        }

        System.out.println(prod);
    }
}