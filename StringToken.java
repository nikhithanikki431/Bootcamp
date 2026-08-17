import java.util.StringTokenizer;
class StringToken{
public static void main(String...args) 
{
String s="Welcome to Java coding world";
StringTokenizer st=new StringTokenizer(s," ");
int tokens=st.countTokens();
System.out.println(tokens);

String[] stoken=new String[tokens];
int i=0;
while(st.hasMoreTokens()){
stoken[i]=st.nextToken();
i++;
}
for(String sss:stoken){
System.out.println(sss);
}

}
}

