public class thirdMaximumNumber {
    public static void main(String[] args) {
        int[] arr={3,2,1};
        System.out.println(thirdMax(arr));
    }
    public static int thirdMax(int[] nums){
        int max=Integer.MIN_VALUE;
        int smax=Integer.MIN_VALUE;
        int tmax=Integer.MIN_VALUE;
        for(int i=0; i<nums.length; i++){
            if(nums[i]>max){
                max=nums[i];
                smax=max;
                tmax=smax;
            }
            else if(nums[i]>smax){
                smax=nums[i];
                tmax=smax;
            }
            else if(nums[i]>tmax){
                tmax=nums[i];
            }
        }
        return (tmax == Long.MIN_VALUE) ? (int) max : (int) tmax;



    }
}
