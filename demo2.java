package Com.Oops;
abstract class demo3{
	void sound();
	
	
}
class demo1 extends demo3{
	void sound() {
		System.out.println("abstraction class is doesn't have body");
	}
}

	public class demo2{
public static void main (String[]args) {
	demo1 x = new demo1();
	x.sound();
	
}
	}
