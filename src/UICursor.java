import LinearDatastructures.StackImpl;

public class UICursor {

    public UICursor() {
    }
    public StackImpl<String> leftStack = new StackImpl<>();
    public StackImpl<String> rightStack = new StackImpl<>();

    public void moveLeft() {
        rightStack.push(leftStack.top());
        leftStack.pop();
    }

    public void moveRight() {
        leftStack.push(rightStack.top());
        rightStack.pop();
    }

    public void delete() {
        leftStack.pop();
    }

    public void type(char c) {
        leftStack.push(String.valueOf(c));
    }

public static void main(String[] args) {
        UICursor cursor = new UICursor();
        cursor.type('H');
        cursor.type('e');
    cursor.type('l');
    cursor.type('l');
    cursor.type('o');
    cursor.type(' ');
    cursor.type('W');
    cursor.type('ä');
    cursor.type('l');
    cursor.type('t');

    cursor.moveLeft();
    cursor.moveLeft();
    cursor.delete();
    cursor.type('e');
    cursor.moveLeft();
    cursor.moveLeft();

    while (!cursor.leftStack.isEmpty()) {
        System.out.print(cursor.leftStack.top());
        cursor.leftStack.pop();
    }
    System.out.println();
    while (!cursor.rightStack.isEmpty()) {
        System.out.print(cursor.rightStack.top());
        cursor.rightStack.pop();
    }

}
}
