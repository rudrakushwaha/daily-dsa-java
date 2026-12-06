class Solution {
    public boolean isValid(String s) {

        // int n = s.length();
        // Stack<Character> st = new Stack<>();

        // for(int i = 0; i < n; i++){

        //         char ch = s.charAt(i);

        //         if(ch == '(' || ch == '{' || ch == '['){
        //             st.push(ch);
        //         } else {

        //             if(st.isEmpty()) return false;
                
        //             if(ch == ')' && st.peek() == '(' || ch == '}' && st.peek() == '{' || ch == ']' && st.peek() == '['){
        //                 st.pop();
        //             } else {
        //                 return false; 
        //             } 
                    
        //         }
            
        // }

        // return st.isEmpty();
 Deque<Character> st = new ArrayDeque<>();

    for (int i = 0; i < s.length(); i++) {

        char ch = s.charAt(i);

        if (ch == '(' || ch == '{' || ch == '[') {
            st.push(ch);
        } else {

            if (st.isEmpty()) return false;

            char top = st.pop();

            if (ch == ')' && top != '(' ||
                ch == '}' && top != '{' ||
                ch == ']' && top != '[') {
                return false;
            }
        }
    }

    return st.isEmpty();
        
    }
}