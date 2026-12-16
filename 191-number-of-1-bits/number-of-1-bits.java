class Solution {
    public int hammingWeight(int n) {

        // int count = 0;

        // while(n != 0){

        //     if( (n & 1) == 1){
        //         count++;
        //     }

        //     n = n >>> 1;
        // }
        
        // return count;

          String binary = Integer.toBinaryString(n);
    int count = 0;

    for (int i = 0; i < binary.length(); i++) {
        if (binary.charAt(i) == '1') {
            count++;
        }
    }

    return count;
    }
}