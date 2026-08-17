import java.io.*;
class Palindrome{
public static void main(String...args) throws IOException
{
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Enter a Number: ");
        String str = br.readLine();

        String rev = "";

        for (int i = str.length() - 1; i >= 0; i--) {
            rev = rev + str.charAt(i);
        }

        if (str.equals(rev)) {
            System.out.println("it is Palindrome");
        } else {
            System.out.println("it is not a Palindrome");
        }
    }
}
