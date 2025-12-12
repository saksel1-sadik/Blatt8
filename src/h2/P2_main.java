package h2;

public class P2_main {

	//einfach verkettete Liste
	
	/*
	 * Sie besteht aus Knoten, welche einerseits einen Datenwert in sich tragen (z.B. ein int), 
	 * und andererseits einen Zeiger auf den Nachfolgeknoten beinhalten. 
	 * Zudem gibt es noch einen Kopfknoten, der keinen Datenwert enthält 
	 * und lediglich auf den ersten Knoten in der Liste verweist.
	 */

    public static void main(String[] args) {

        SimpleList myList = new SimpleList();

        myList.append(12);
        myList.append(45);
        myList.append(66);
        myList.append(12);
        myList.append(45);
        myList.append(60);

        System.out.println("Start:");
        myList.printList();

        myList.insertAfter(45, 4);
        System.out.println("Nach insertAfter(45,4):");
        myList.printList();

        System.out.println("findFirst(45): " + myList.findFirst(45).value);

        myList.delete(45);
        System.out.println("Nach delete(45):");
        myList.printList();
    }
}

