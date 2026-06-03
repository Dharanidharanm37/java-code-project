package heirarchical;

class dad{
	void money() {
		System.out.println("have money");
	}
}
class son extends dad{
	void bike() {
		System.out.println("have bike");
	}
}
class daugter extends dad{
	void phone() {
		System.out.println("have phone");
	}
}
public class mainclass {

	public static void main(String[] args) {
		daugter d=new daugter();
		son s=new son();
		d.phone();
		d.money();
		s.bike();
		s.money();
		

	}

}
