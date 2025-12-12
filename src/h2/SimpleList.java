package h2;

public class SimpleList {
	
	Node head;
	
	public SimpleList(){
		head = new Node(Integer.MIN_VALUE);			// Kopfknoten ohne echten Wert
	}
	
	Node getFirst(){								// Gibt den ersten echten Knoten zurück (oder null)
		return head.next;		
	}
	
	Node getLast() {								// Gibt den letzten Knoten zurück (oder null)
		if (head.next == null)
            return null;

        Node current = head.next;
        while (current.next != null) {
            current = current.next;
        }

        return current;
	}
	
	void append(int newValue) {						// Fügt einen Wert hinten an
		Node newNode = new Node(newValue);

        Node last = getLast();
        if (last == null) {
            head.next = newNode;
        } else {
            last.next = newNode;
        }
	}
	
	Node findFirst(int value) {						// Findet das erste Vorkommen eines Wertes
		Node current = head.next;

        while (current != null) {
            if (current.value == value)
                return current;

            current = current.next;
        }

        return null;  // nicht gefunden
	}
	
	boolean insertAfter(int preValue, int newValue){		// Fügt newValue nach dem Knoten ein, der preValue enthält
		
		Node found = findFirst(preValue);

        if (found == null)
            return false;

        Node newNode = new Node(newValue);
        newNode.next = found.next;
        found.next = newNode;

        return true;
	}
	
	boolean delete(int value) {					 // Löscht den ersten Knoten mit value
		
		Node prev = head;
        Node current = head.next;

        while (current != null) {
            if (current.value == value) {
                
                prev.next = current.next;		// Überspringe den current-Knoten
                return true;
            }
            prev = current;
            current = current.next;
        }

        return false; // nicht gefunden
		
	}
	
	// Hilfsmethode für Testausgabe
    public void printList() {
        Node current = head.next;
        while (current != null) {
            System.out.print(current.value);
            if (current.next != null) System.out.print(", ");
            current = current.next;
        }
        System.out.println();
    }

}
