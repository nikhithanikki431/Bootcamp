class Even{
public static void main(String[]args){
int sum=0;
int d;
int n=Integer.parseInt(args[0]);
while(n>0){
d=n%10;
if(d%2==0)sum=sum+d;
n/=10;
}
System.out.println(sum);
}
}

