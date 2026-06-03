package mulinher;

class gandpa{
	void money() {
		System.out.println("have money");
	}
}
class dad extends gandpa{
	void bike() {
		System.out.println("have bike");
	}
}
class son extends dad{
	void phone() {
		System.out.println("have phone");
	}
}
public class mainclass {

	public static void main(String[] args) {
		son s=new son();
		s.bike();
		s.money();
		s.phone();
	}

}
