class EvenOddCount {
    public static void main(String[] args) {
        int[] arr = {10, 2, 7, 43, 94, 85};

        int evenCount = 0;
        int oddCount = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                evenCount++;
            } else {
                oddCount++;
            }
        }
        System.out.println("Number of even elements = " + evenCount);
        System.out.println("Number of odd elements = " + oddCount);
    }
}
