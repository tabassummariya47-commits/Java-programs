public class RemoveDuplicates {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 2, 4, 1, 5};
        int n = arr.length;

        int newLength = n;
        for (int i = 0; i < newLength; i++) {
            for (int j = i + 1; j < newLength; j++) {
                if (arr[i] == arr[j]) {
                    for (int k = j; k < newLength - 1; k++) {
                        arr[k] = arr[k + 1];
                    }
                    newLength--; 
                    j--; 
                }
            }
        }
        System.out.println("Array without duplicates: ");
        for (int i = 0; i < newLength; i++) {
            System.out.println(arr[i] + " ");
        }
    }
}
