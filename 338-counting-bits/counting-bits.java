class Solution {
    public int[] countBits(int n) {

        int[] ans = new int[n+1];
        
        for(int i = 0 ; i <= n ; i++){
            numberOfOnes(i, ans);
        }

        return ans;

    }

    public void numberOfOnes(int n, int[] ans){

        int count = 0;
        int num = n;

        while(n!=0){

            if( (n  & 1) == 1) count++;

            n = n >>> 1;

        }

        ans[num] = count;
    }
}