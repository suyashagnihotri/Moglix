import java.util.Stack;

public class Moglix {

    public static int longestValidParentheses(String s) {
        Stack<Integer> st = new Stack<>();
        st.push(-1);
        int res = 0;

        for (int idx = 0; idx < s.length(); idx++) {
            if (s.charAt(idx) == '(') {
                st.push(idx);
            } else {
                st.pop();

                if (st.isEmpty()) {
                    st.push(idx);
                } else {
                    res = Math.max(res, idx - st.peek());
                }
            }
        }

        return res;
    }

    public static void main(String[] args) {
        System.out.println(longestValidParentheses(")()())")); // 4
    }
}
