import java.util.*;

class Solution {
    public String removeDuplicateLetters(String s) {
        Deque<Character> stack = new ArrayDeque<>();
        HashMap<Character, Integer> map = new HashMap<>();

        // 문자 마지막 위치 저장 나중에 등장하는지 판별
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i), i);
        }

        for (int i = 0; i < s.length(); i++) {
            char cur = s.charAt(i);

            if (stack.contains(cur)) {
                continue;
            }

            // 값이 크면서 이후에 등장하면 스택에서 제거
            while (!stack.isEmpty()
                    && cur < stack.peek()
                    && i < map.get(stack.peek())) {
                stack.pop();
            }

            stack.push(cur);
        }

        StringBuilder builder = new StringBuilder();

        while (!stack.isEmpty()) {
            builder.append(stack.removeLast());
        }

        return builder.toString();
    }
}