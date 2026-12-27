class Solution {
    public int smallestRepunitDivByK(int k) {
        int re=1;
        int n=0;
        while(re<=k){
            n=(n*10+1)%k;
            if(n==0){
                return re;
            }
            re++;
        }
        return -1;
    }
}
