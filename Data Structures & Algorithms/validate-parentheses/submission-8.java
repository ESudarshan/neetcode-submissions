class Solution {
    public boolean isValid(String s) {
        char[] chars = s.toCharArray();   
        Stack<Character> stack = new Stack<>();
        Map<Character, Character> map = new HashMap<>();
        map.put(')', '(');
        map.put('}', '{');
        map.put(']', '[');

        for(char ch : chars) {
            if(!map.containsKey(ch)) {
                stack.push(ch);
            } else {
                if(stack.isEmpty()) {
                    return false;
                }
                char poped = stack.pop();
                if(poped != map.get(ch)) {
                    return false;
                }
            }
        }
        if(!stack.isEmpty()) {
            return false;
        }
        return true;
    }
}
