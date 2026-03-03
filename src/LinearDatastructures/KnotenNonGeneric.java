package LinearDatastructures;

public class KnotenNonGeneric {

	private Object object; 		// Das zu verwaltende Datenelement
	private KnotenNonGeneric next; 	// Referenz auf den nächsten Knoten

	public KnotenNonGeneric(Object object, KnotenNonGeneric next) {
		this.object = object;
		this.next = next;
	}
	/** Setzt die Referenz auf den Nachfolger-Knoten */
	public void setNext(KnotenNonGeneric next){
		this.next=next;
	}
	/** Gibt das Datenelement des Knotens zurück */
	public Object getElement() { 				// Gibt das gespeicherte Objekt aus
		return object;
	}

	/** Gibt den Nachfolge-Knoten zurück */
	public KnotenNonGeneric getNext() {
		return next;
	}
}
