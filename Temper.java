import java.io.*;

class Temper
{
public static void main(String []args) throws IOException
{
InputStreamReader isr = new InputStreamReader(System.in);
BufferedReader br = new BufferedReader(isr);
System.out.println("Enter the Temperature");
double Temper =Double.parseDouble(br.readLine());
System.out.println(Temper);
double F1 = (9.0/5.0)*Temper;
double F= F1+32;
System.out.println(F);
}
}


