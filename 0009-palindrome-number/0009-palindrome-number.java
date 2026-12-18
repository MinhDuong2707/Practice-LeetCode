class Solution {
    public boolean isPalindrome(int x) {
        if(x<0) return false;
        int re=x;
        int a=0;
        int b=0;
        while(x!=0){
            b*=10;
            a=x%10;
            x-=a;
            x/=10;
            b+=a;
        }
        return b==re;
    }
}