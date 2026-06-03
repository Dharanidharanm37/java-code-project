package hybrid;

class animal{
	void eat() {
		System.out.println("can eat");
	}
}
class dog extends animal{
	void bark() {
		System.out.println("will bark");
	}
}
class cat extends animal{
	void meow() {
		System.out.println("meow meow");
	}
}
class puppy extends dog{
	void weep() {
		System.out.println("will weep");
	}
}
public class mainclass {

	public static void main(String[] args) {
		puppy p=new puppy();
		cat c=new cat();
		p.weep();
		p.bark();
		c.eat();
		c.meow();
		p.eat();

	}

}
