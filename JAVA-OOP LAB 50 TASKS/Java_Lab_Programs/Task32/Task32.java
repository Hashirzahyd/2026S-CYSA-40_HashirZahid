class Stack {
    private char[] data;
    private int top = -1;

    Stack(int size) {
        data = new char[size];
    }

    boolean isEmpty() {
        return top == -1;
    }

    boolean isFull() {
        return top == data.length - 1;
    }

    void push(char c) {
        if (isFull()) {
            System.out.println("Stack Overflow");
            return;
        }
        top++;
        data[top] = c;
    }

    char pop() {
        if (isEmpty()) {
            System.out.println("Stack Underflow");
            return '\0';
        }
        char c = data[top];
        top--;
        return c;
    }

    char peek() {
        if (isEmpty()) {
            System.out.println("Stack is empty");
            return '\0';
        }
        return data[top];
    }
}

public class Task32 {
    static boolean isBalanced(String s) {
        Stack st = new Stack(s.length());
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (c == '(' || c == '{' || c == '[') {
                st.push(c);
            } else if (c == ')' || c == '}' || c == ']') {
                if (st.isEmpty()) return false;
                char open = st.pop();
                if (c == ')' && open != '(') return false;
                if (c == '}' && open != '{') return false;
                if (c == ']' && open != '[') return false;
            }
        }
        return st.isEmpty();
    }

    public static void main(String[] args) {
        Stack small = new Stack(2);
        small.push('a');
        small.push('b');
        small.push('c');
        System.out.println("peek = " + small.peek());
        small.pop();
        small.pop();
        small.pop();
        System.out.println(isBalanced("{[()]}"));
        System.out.println(isBalanced("([)]"));
        System.out.println(isBalanced("(("));
        System.out.println(isBalanced(")("));
        System.out.println(isBalanced(""));
    }
}
