class Solution {
    public int pivotInteger(int n) {
        if(n==1) return 1;
        else{
            int x=n;
            int sum=0;
            int sumo=0;
            while(n>=1){
                sum+=n;
                n--;
            }
            while(x>=1){
                sum-=x;
                sumo+=x;
                x--;
                if(sumo+x==sum){
                    return x;
                }
            }
            return -1;
        }
    }
}