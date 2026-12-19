class Solution {
    public boolean checkInclusion(String s1, String s2) {

        // if(s1.length() > s2.length()) return false;

        if(s1.length() > s2.length()) return false;

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];
        int windowSize = s1.length();
        int len2 = s2.length();

        //counting freq of each characters of s1
        for(char ch: s1.toCharArray()){
            s1Count[ch - 'a']++;
        }

        // //checking first window
        // for(int i = 0 ; i < windowSize; i++){
        //     windowCount[s2.charAt(i) - 'a']++;
        // }
        // if(match(s1Count, windowCount)) return true;

        // //otherwise keep sliding window
        // for(int right = windowSize; right < len2; right++){

        //     //including next character
        //     windowCount[s2.charAt(right) - 'a']++;

        //     //excluding previous character outside window
        //     int left = right - windowSize;
        //     windowCount[s2.charAt(left) - 'a']--;

        //     if(match(s1Count, windowCount)) return true;
        // }

        // return false;


        //checking only in one loop
        for(int right = 0 ;  right < len2; right++){

            //include the character
            windowCount[s2.charAt(right) - 'a']++;

            //exlude the left character if window exceeds
            if(right >= windowSize){
                int left = right - windowSize;
                windowCount[s2.charAt(left) - 'a']--;
            }

            //if window is in required size
            if(right >= windowSize - 1){
                if (match(s1Count, windowCount)) {
                return true;
                }
            }

        }

        return false;



    }

    //    int[] s1Count = new int[26];
    //    int[] windowCount = new int[26];

    //     //counting frequencies of each characters of s1;
    //     for(char ch: s1.toCharArray()){
    //         s1Count[ch - 'a']++;
          
    //     }

    //     int windowSize = s1.length();  
    //     int len2 = s2.length(); 


    //     //checking first window
    //     for(int i = 0 ; i < windowSize; i++){
    //         windowCount[s2.charAt(i) - 'a']++;
    //     }

    //     if(match(s1Count, windowCount)) return true;

    //     //otherwise keep sliding window
    //     for(int right = windowSize; right < len2; right++){

    //         //including next element
    //         windowCount[s2.charAt(right) - 'a']++;

    //         //reducing previous window element
    //         int left = right - windowSize;
    //         windowCount[s2.charAt(left) - 'a']--;

    //         if(match(s1Count, windowCount)) return true;
    //     }
    //     return false;

// =============================================

    //      if(s1.length() > s2.length()) return false;


    //     int[] count = new int[26];

    //     for (char c : s1.toCharArray()) {
    //         count[c - 'a']++;
    //     }

    //     int left = 0;
    //     int right = 0;
    //     int needed = s1.length();

    //     while (right < s2.length()) {

    //         char c = s2.charAt(right);

    //         if (count[c - 'a'] > 0) {
    //             needed--;
    //         }

    //         count[c - 'a']--;
    //         right++;

    //         if (right - left == s1.length()) {

    //             if (needed == 0) {
    //                 return true;
    //             }

    //             char leftChar = s2.charAt(left);

    //             count[leftChar - 'a']++;

                

    //             left++;
    //         }
    //     }

    //     return false;
        
    // }

    public boolean match(int[] s1Count, int[] windowCount){

        for(int i = 0 ; i< 26; i++){
            if(s1Count[i] != windowCount[i]){
                return false;
            }
        }

        return true;
    }
}