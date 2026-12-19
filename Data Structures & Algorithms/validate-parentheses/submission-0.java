class Solution {
    public boolean isValid(String s) {
        Deque<Character> par = new ArrayDeque<>();
        for(int i = 0; i<s.length(); i++) {
            char ch = s.charAt(i);
            if(ch == '('
            || ch == '{'
            || ch == '[') {
                par.push(ch);
            } else if(ch == ')') {
                if(par.isEmpty() || par.peek() != '(') {
                    return false;
                }
                par.pop();
            } else if(ch == '}') {
                if(par.isEmpty() || par.peek() != '{') {
                    return false;
                }
                par.pop();
            } else if(ch ==']') {
                if(par.isEmpty() || par.peek() != '[') {
                    return false;
                }
                par.pop();
            }
        }
        return par.isEmpty();
    }
}
