class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1, zeroCount = 0;
        for(int num:nums) {
            if(num !=0)
                product = product * num;
            else 
                zeroCount++;
        }
        if(zeroCount > 1)
            return new int[nums.length];
        System.out.println(product);
        int[] out = new int[nums.length];
        for(int i=0; i<=nums.length-1; i++) {
            if(zeroCount > 0) 
                out[i] = (nums[i] == 0) ? product : 0;
            else 
                out[i] = product/nums[i];
        }
        return out;
    }
}  
