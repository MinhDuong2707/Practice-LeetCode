class Solution {
    public int pivotInteger(int n) {
        int x=0;
        if(n==1) return 1;
        else{
            int a=0;
            int b=0;
            for(int i=n; i>=1; i--){
                for(int j=i; j>=1; j--){
                    b+=j;
                }
                a+=i;
                if(a==b) return i;
                b=0;
            }
            return -1;
        }
    }
}