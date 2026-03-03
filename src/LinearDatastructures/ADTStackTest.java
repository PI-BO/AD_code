package LinearDatastructures;

import org.junit.rules.ExpectedException;
import org.junit.Rule;
import org.junit.Test;

import static org.junit.Assert.*;

public class ADTStackTest { //Testing here: the implementation StackImpl<Integer>
    @Rule
    public final ExpectedException exception = ExpectedException("Expected Exception!");
    @Test
    public void testStacksADTSpecification() {
        Integer e = Integer.valueOf(324);

        //Test isEmpty
        assertTrue(new StackImpl<Integer>().isEmpty());
        assertFalse(new StackImpl<Integer>().push(e).isEmpty());

        //Test top
        assertEquals(e, new StackImpl<Integer>().push(e).top());

        //Test pop
        assertEquals(new StackImpl<Integer>(), new StackImpl<Integer>().push(e).pop());

    }
    private ExpectedException ExpectedException(String string) {
        return null;
    }
    @Test
    public void testPopOnCreate() throws Exception {
        exception.expect(IllegalStateException.class);
        new StackImpl<Integer>().pop();
    }
    @Test
    public void testTopOnCreate() throws Exception {
        exception.expect(IllegalStateException.class);
        new StackImpl<Integer>().top();
    }

    @Test
    public void testEquality() {    //Test that Equality check works ok
        Integer e = Integer.valueOf(324);
        assertEquals(new StackImpl<Integer>().push(e), new StackImpl<Integer>().push(324));
        assertNotEquals(new StackImpl<Integer>().push(4), new StackImpl<Integer>().push(e));
        assertNotEquals(new StackImpl<Integer>(), new StackImpl<Integer>().push(e));
    }
}