/*
 1. Java: Braces
Implement a Parser class that checks if a string of brackets is balanced.
A string of brackets { }, ( ), is balanced if one of these conditions is met:
It is an empty string
If strings a and b are balanced, then ab is balanced
If string a is balanced, then (a) and {a} are balanced
The class should return the string "true" if a string is balanced, "false" otherwise.
Example 1
Suppose s = ["{}()", "{()}", "({()})"]
Output: All three return "true".
"{}()" is balanced because "{}" and "()" are both balanced
"{()}" is balanced because "()" is balanced
"({()})" is balanced because "{()}" is balanced
Example 2
Suppose s = ["{}(", "({))", "((", "}{"]
Output: All four return "false".
"{}(" is unbalanced due to the open "("
"({))" is unbalanced due to ")" before "(" is closed
"((" is unbalanced because neither "(" is closed
"}{" is unbalanced because "}" comes before a "{" and the final "{" is not closed
Constraints
Each string consists only of the characters {, }, (, and ).
Each string has fewer than 50 characters.
*/

import java.util.*;

class Parser {
    static String isBalanced(String s) {
        Stack<Character> stack = new Stack<>();

        for (char c : s.toCharArray()) {

            // Aberturas
            if (c == '{' || c == '(') {
                stack.push(c);
            }

            // Fechamentos
            else if (c == '}' || c == ')') {

                if (stack.isEmpty()) {
                    return "false";
                }

                char top = stack.pop();

                if ((c == '}' && top != '{') ||
                    (c == ')' && top != '(')) {
                    return "false";
                }
            }
        }

        return stack.isEmpty() ? "true" : "false";
    }
}

class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextLine()) {
            String line = sc.nextLine().trim();
            if (line.isEmpty()) continue;

            System.out.println(Parser.isBalanced(line));
        }

        sc.close();
    }
}
