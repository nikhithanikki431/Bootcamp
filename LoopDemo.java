class LoopDemo{
	public static void main(String...args){
		int i,count=0;
		i=1;
		do{
		i=i*4;
		++count;
		}while(i<=300);
		System.out.println(count);
	int num1=Integer.parseInt(args[0]);
	int num2=Integer.parseInt(args[1]);
	int d1=num1%10;
	int d2=num2%10;
int sum= d1+d2;
		System.out.println(sum);


}
}
	