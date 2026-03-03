package BinarySeachTree_P_Lsg;

public class Baumknoten {

    Baumknoten erstesKind;
    Baumknoten zweitesKind;
    Integer wert;

		Baumknoten(Integer wert) {
			wert=wert;
		}
		public int height() {
				int leftHeight = 0; int rightHeight = 0;
				if(erstesKind != null)
						leftHeight = erstesKind.height();
				if(zweitesKind!= null)
						rightHeight = zweitesKind.height();
				return (1 + Math.max(leftHeight, rightHeight));

		}
}
