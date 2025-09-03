public class maxConsecutiveOnes {
    public static void main(String[] args) {
        int[] arr={1,1,0,1,1,1};
        System.out.println(maxOnes(arr));

    }
    public static int maxOnes(int[] nums){
        int cnt=0;
        int maxi=0;
        for(int i=0; i<nums.length; i++){
            if(nums[i]==1){
                cnt++;
            }
            else{
                cnt=0;
            }
            maxi=Math.max(maxi,cnt);
        }
        return maxi;
    }
}
