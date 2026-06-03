package practice;

//constructor parameter
public class construc{
	int mark;
	String name;
	construc(int a,String b) {
		mark=a;
		name=b;
	}
	public static void main(String[] args) {
		construc c1=new construc(50, "dhran");
		construc c2=new construc(50, "kannan");
		System.out.println(c1.mark);
		System.out.println(c1.name);
		System.out.println(c2.mark);
		System.out.println(c2.name);	
	}

}
