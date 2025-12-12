package p2;

public class P2_main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		System.out.println(shortenToLowerCase("RindfLeischetikETTierung", 13));
	}
	
	//shortenToLowerCase (Arbeiten mit der API)
	
	/*
	 * Die Methode soll den übergebenen String um die übergebene Anzahl an Zeichen kürzen, 
	 * sodass die letzten n Zeichen entfernt werden, wobei n für die übergebene Zahl steht. 
	 * 
	 * Anschließend soll der daraus resultierende String ausschließlich in Kleinbuchstaben zurückgegeben werden.
	 * 
	 * Sollte die übergebene Zahl n größer oder gleich der Anzahl an Zeichen sein, 
	 * die im übergebenen String sind, soll ein leerer String zurückgegeben werden. 
	 * 
	 * Sie können davon ausgehen, dass n nicht negativ ist.
	 * 
	 * Beispiel:
	 * shortenToLowerCase("RindfLeischetikETTierung", 13) liefert "rindfleisch" zurück.
	 */
	
	public static String shortenToLowerCase(String input, int shortenBy) {
		 
		if (shortenBy >= input.length() ) {
			return "";
		} else {
			input = input.substring(0, input.length() - shortenBy);
			input = input.toLowerCase();
		}
		
		return input; 
		 
		  
	 }

}
