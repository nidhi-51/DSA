class Solution {
    public boolean isPalindrome(int x) {
        int original=x;
        int sum =0;
        if(x<0){
            return false;
        }
        while(x!=0){
            int rem = x%10;
            sum = sum*10+rem;
            x= x/10;
        }
        if(sum==original){
            return true;
        }
        return false;
    }
}