package h1;

public class Bruch {
	
	//Bruch hat als Objektattribute die int-Attribute zaehler und nenner.
	
	int zaehler, nenner;
	
	//Konstruktor
	
	Bruch(int zaehler, int nenner){
		if (nenner != 0) {
			this.zaehler = zaehler;
			this.nenner = nenner;
		}
	}

	//Methoden ggT, shorten und hasSameValueAs
	
	/*
	 * Die Methode ggT soll den größten gemeinsamen Teiler von x und y berechnen und zurückgeben.
	 * 
	 * Eine Variante des euklidischen Algorithmus kann man sich wie folgt aufschreiben: 
	 * Seien a und b positive, ganze Zahlen und sei a größer als b. 
	 * Dann können wir folgende Berechnungen durchführen, 
	 * die erst dann aufhören, wenn das r „ganz rechts“ den Wert 0 annimmt.
	 */
	
	private int ggT (int x, int y) { 
		
		int r = 1;
			
		while (r != 0) {
			r = x % y;
			x = y;
			y = r;
		}
		
		return x;
		
	}
	
	/*
	 * Die Methode shorten() soll den aufrufenden Bruch mit Hilfe der Methode ggT() kürzen. 
	 * Die gekürzten Werte sollen dementsprechend in zaehler bzw. nenner gespeichert werden.
	 */
	
	public void shorten() {
		int ggT = ggT(zaehler, nenner);
		this.nenner = this.nenner / ggT;
		this.zaehler = this.zaehler / ggT;
	}
	
	public boolean hasSameValueAs (Bruch b) {
		this.shorten();
		b.shorten();
		
		return (this.zaehler == b.zaehler && this.nenner == b.nenner);
	}
}
