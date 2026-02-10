
// Type Promotion in Expressions
// 1. Java automatically promotes each byte, short, or char operand to int when evaluating an expression.
// 2. If one operand is long, float or double the whole expression is promoted to long, float, or double respectively.

public class TypePromotion {
    public static void main(String[] args) {
        byte a='a';
        byte b='b';
        int c=b-a;
        System.out.println(c);
    }
}