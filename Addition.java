class Addition{
private int nOne,nTwo,sum;

	public int getOne(){
return this.nOne;
}
	public void setOne(int nOne){
this.nOne=nOne;
}
	public int getTwo(){
return this.nTwo;
}
	public void setTwo(int nTwo){
this.nTwo=nTwo;
}
	public int getSum(){
return this.sum;
}
	public void setSum(int sum){
this.sum=sum;
}

public void add()
{
	setSum(getOne()+getTwo());
}
}