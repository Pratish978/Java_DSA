//Type Conversion:-
                 // a.Type Compatible.
                 //b.Destination type > Source Type.


public class TypeConversion {
    public static void main(String[] args) {
        int a=10;
        long b=a;//Type Compatible and Destination
        System.out.println(b);//It Will Convert int to long and print the value of b.

        // long a=10;
        // int b=a;//Type Compatible but Destination Type is smaller than Source Type.
        // System.out.println(b);//It Will Convert long to int and print the value of b.
    }
}

// byte -> Short -> Int -> Long -> Float -> Double