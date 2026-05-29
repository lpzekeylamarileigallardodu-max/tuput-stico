package com.xdxd.lolol.Tools;

import java.util.Stack;

public class Calculadora {

    private static int precedencia(char op) {
        if (op == '+' || op == '-') return 1;
        if (op == '*' || op == '/') return 2;
        return 0;
    }

    public static String convertirApostfix(String infix) {
        StringBuilder result = new StringBuilder();
        Stack<Character> stack = new Stack<>();

        for (char c : infix.toCharArray()) {
            if (c == ' ') continue;

            if (Character.isDigit(c) || c == '.') {
                result.append(c);
            } else if (c == '(') {
                stack.push(c);
            } else if (c == ')') {
                while (!stack.isEmpty() && stack.peek() != '(')
                    result.append(' ').append(stack.pop());
                if (!stack.isEmpty()) stack.pop();
            } else {
                result.append(' ');
                while (!stack.isEmpty() && precedencia(stack.peek()) >= precedencia(c))
                    result.append(stack.pop()).append(' ');
                stack.push(c);
            }
        }

        while (!stack.isEmpty())
            result.append(' ').append(stack.pop());

        return result.toString().trim();
    }

    public static String resolverExpresionPostfix(String postfix) {
        Stack<Double> stack = new Stack<>();

        for (String token : postfix.split("\\s+")) {
            if (token.isEmpty()) continue;

            if (token.matches("-?\\d+(\\.\\d+)?")) {
                stack.push(Double.parseDouble(token));
            } else {
                double b = stack.pop();
                double a = stack.pop();
                switch (token.charAt(0)) {
                    case '+': stack.push(a + b); break;
                    case '-': stack.push(a - b); break;
                    case '*': stack.push(a * b); break;
                    case '/': stack.push(a / b); break;
                }
            }
        }

        double res = stack.pop();
        if (res == Math.floor(res) && !Double.isInfinite(res))
            return String.valueOf((long) res);
        return String.valueOf(res);
    }
}