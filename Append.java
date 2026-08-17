import java.io.*;
class Append{
public static void main(String...args) 
{
StringBuffer sb1= new StringBuffer("Hello");
sb1.append("World");
System.out.println(sb1);
sb1.insert(5,"Hi");
System.out.println(sb1);
sb1.reverse();
System.out.println(sb1);

}
}
