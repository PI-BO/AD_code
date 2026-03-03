package LinearDatastructures;

public class QueueMainTesting {

	public static void main(String[] args) {

		/*
		Stapel k = new Stapel();

		for(int i=0; i<10; i++)
			k.push(i);

		while(!k.isEmpty()){
			System.out.println(k.element());
			k.pop();
		}
		*/

		QueueImpl<Object> k = new QueueImpl<Object>();
		int[] a = {8,7,6,5,4,3,2,1};
		for(int i=0; i<a.length / 2; i++) {
			k.enqueue(a[2 * i]);
			k.enqueue(a[2 * i + 1]);
			k.dequeue();
		}

		k.enqueue("Ich bin auch ein Objekt!");
		k.enqueue(3.78);

		while(!k.isEmpty()){
			System.out.println(k.front());
			k.dequeue();
		}
	}
}
