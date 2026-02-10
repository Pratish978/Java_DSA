public class DataTypes {
    public static void main(String[] args) {
        byte v=8;//Byte data type only stores whole numbers from -128 to 127. It is used to save memory in large arrays where the memory savings actually matters.
        int a=10; //Integer data type.
        float b=3.14f; //Float data type.f is used to specify that the number is a float literal. By default, decimal numbers are treated as double in Java, so we need to add 'f' to indicate that it's a float.
        double c=3.141592653589793; //Double data type
        char d='A'; //Character data type
        boolean e=true; //Boolean data type
        short s=100; //Short data type is a 16-bit signed integer that can store values from -32,768 to 32,767. It is used to save memory in large arrays where the memory savings actually matters.
        String name="Pratish"; //String data type

        System.out.println(v);
        System.out.println(a);
        System.out.println(b);
        System.out.println(c);
        System.out.println(d);
        System.out.println(e);
        System.out.println(s);
        System.out.println(name);
    }
}
