package h1;

public class H1_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Bruch bruch = new Bruch(4,3);
		//bruch.shorten();
		System.out.println(bruch.zaehler + " : " + bruch.nenner);
		
		Bruch bruch2 = new Bruch(8,6);
		//bruch2.shorten();
		System.out.println(bruch2.zaehler + " : " + bruch2.nenner);
		
		System.out.println(bruch.hasSameValueAs(bruch2));
		System.out.println(bruch2.hasSameValueAs(bruch));

	}
	
	//ggT - Bruch
	
	

}
