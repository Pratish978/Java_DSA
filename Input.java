import java.util.*;

public class Input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // String input = sc.next(); only takes input until space is encountered.
        // System.out.println(input);

        String name= sc.nextLine();//nextLine takes input until the end of the line is reached.
        System.out.println(name);
    }
}
//next is used to take input until space is encountered and nextLine is used to take input until the end of the line is reached.
//nextLine is used to take input until the end of the line is reached. It can take multiple words as input.
//nextInt is used to take integer input and nextDouble is used to take double input.
