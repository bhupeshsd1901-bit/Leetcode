class Solution {
    public int findNumbers(int[] nums) {
        int count=0;
        for(int it:nums){
            int c=0;
            int temp=it;
            while(temp!=0){
                c++;
                temp=temp/10;
            }
            if(c%2==0){
                count++;
            }
            
        }
        return count;
    }
}