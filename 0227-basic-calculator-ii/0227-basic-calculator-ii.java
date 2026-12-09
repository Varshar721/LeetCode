class Solution {
    public int calculate(String s) {
        int result = 0;
int lastNumber = 0;
int number = 0;
char operator = '+';

for (int i = 0; i < s.length(); i++) {
    char ch = s.charAt(i);

    if (Character.isDigit(ch)) {
        number = number * 10 + (ch - '0');
    }

    if ((!Character.isDigit(ch) && ch != ' ') || i == s.length() - 1) {

        if (operator == '+') {
            result += lastNumber;
            lastNumber = number;
        } 
        else if (operator == '-') {
            result += lastNumber;
            lastNumber = -number;
        } 
        else if (operator == '*') {
            lastNumber *= number;
        } 
        else if (operator == '/') {
            lastNumber /= number;
        }

        operator = ch;
        number = 0;
    }
}

return result + lastNumber;
        
    }
}