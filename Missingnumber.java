public class Missingnumber {
    public static void main(String[] args) {
        int[] arr = {12, 13, 14, 16}; 
        int first = arr[0];
        int last = arr[0];
        int actualSum = 0;
        for (int num : arr) {
            if (num < first) first = num;
            if (num > last) last = num;
            actualSum += num;
        }
        int expectedSum = 0;
        for (int i = first; i <= last; i++) {
            expectedSum += i;
        }
        int missing = expectedSum - actualSum;
        System.out.println("Missing number is: " + missing);
    }
}

