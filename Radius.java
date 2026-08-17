import java.io.*;

class Radius
{
public static void main(String []args) throws IOException
{
InputStreamReader isr = new InputStreamReader(System.in);
BufferedReader br = new BufferedReader(isr);
System.out.println("Enter the Radius");
int r =Integer.parseInt(br.readLine());
System.out.println(r);
double Area = (3.14)*r*r;
double Peri= 2*3.14*r;
System.out.println(Area);
System.out.println(Peri);
}
}
