package LinearDatastructures;

public class Stapel<T> {
	
		private Knoten<T> start = null;
		
		public void push(Object object) { 				// Speichert ein neues Objekt
			start = new Knoten(object, start);
		}
		
		public T element() { 						// Gibt das oberste Objekt wieder
			if(!empty())
				return start.getElement();
			else
				return null;
		}
		
		public boolean empty() { 						// Pr�ft, ob der Stapel leer ist
			return start == null;
		}
		
		public void pop() { 							// Entfernt das oberste Objekt aus dem Stapel
			
			if(!empty())
				start = start.getNext();
		}
	}

