class SumApproach {
    public static void main(String[] args) {
        int[] a = {9, 6, 4, 2, 3, 5, 7, 0, 1};
        int n = a.length;
        long sum = 0;

        long expectedSum = (long) n * (n + 1L) / 2;

        for (int num : a) {
            sum += num;
        }

        System.out.println("Missing number: " 
                           + (expectedSum - sum));
    }
}
