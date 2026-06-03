package singleinheri;


class dad{
	void money() {
		System.out.println("have money");
	}
}
class son extends dad{
	void phone() {
		System.out.println("have phone");
		}
}
public class animal {
	public static void main(String[] args) {
		son s=new son();
		s.phone();
		s.money();
	}
}
