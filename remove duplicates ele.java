public class RemoveDuplicates {
    public static void main(String[] args) {

        int arr[] = {10, 20, 30, 20, 40, 10, 50};

        System.out.println("Array after removing duplicates:");

        for (int i = 0; i < arr.length; i++) {

            int count = 0;

            for (int j = 0; j < i; j++) {

                if (arr[i] == arr[j]) {
                    count++;
                    break;
                }
            }

            if (count == 0) {
                System.out.print(arr[i] + " ");
            }
        }
    }
}
