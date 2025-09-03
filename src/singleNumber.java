public class singleNumber {
    public static void main(String[] args) {
        int[] arr={2,2,1};
        System.out.println(single(arr));
    }
    public static int single(int[] nums) {
        int result = 0;
        for (int i = 0; i < nums.length; i++) {
            result ^= nums[i];
        }
        return result;
    }

}
