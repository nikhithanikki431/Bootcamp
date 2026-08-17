import java.io.*;
class MainInputDemo
{
	public static void main(String...args) throws IOException
	{
		InputStreamReader isr = new InputStreamReader(System.in);
		BufferedReader br = new BufferedReader(isr);
		System.out.println("Enter your name");
		String str = br.readLine();
		
		System.out.println(str);
		
		System.out.println("Enter your total marks out of 300");
		int total = Integer.parseInt(br.readLine());
		
		System.out.println(total);
		

		System.out.println("Enter your cgpa");
		double cgpa =Double.parseDouble(br.readLine());		 		System.out.println(cgpa);

		
	}
}