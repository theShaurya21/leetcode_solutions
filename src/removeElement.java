public class removeElement {
    public static void main(String[] args) {
        int[] arr={0,1,2,2,3,0,4,2};
        int val=2;
        int len=remove_Element(arr,val);
        System.out.println(len);
        for(int i=0;i<len;i++){
            System.out.print(arr[i]+" ");
        }
    }
    public static int remove_Element(int[] nums, int val) {
        int k=0;
        int[] temp;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=val){
                nums[k]=nums[i];
                k++;

            }
        }
        return k;

    }
}
