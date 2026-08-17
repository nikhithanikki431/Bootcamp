import java.util.*;
class ScanArr{
public static void main(String[]args)
{
Scanner sc=new Scanner(System.in);
int arr[]=new int[50];
int n,i,sum=0;
System.out.println("Enter number of elements:");
n=sc.nextInt();
for(i=0;i<n;i++)
{
arr[i]=sc.nextInt();
System.out.println(arr[i]);
sum+=arr[i];
}
System.out.println("Sum is:"+sum);

}
}


