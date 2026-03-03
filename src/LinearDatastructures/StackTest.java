package LinearDatastructures;

import static org.junit.Assert.*;

import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.ExpectedException;


public class StackTest {

    @Rule
    public final ExpectedException exception = ExpectedException.none();
    @Test
    public void testStacksADTSpecification() {

        Integer e = new Integer(324);

        //Test isEmpty
        assertTrue(new StackImpl<Integer>().isEmpty());
        assertFalse(new StackImpl<Integer>().push(e).isEmpty());

        //Test top
        exception.expect(IllegalStateException.class);
        new StackImpl<Integer>().top();
        assertEquals(e,new StackImpl<Integer>().push(e).top());

        //Test pop
        exception.expect(IllegalStateException.class);
        new StackImpl<Integer>().pop();
        assertEquals(new StackImpl<Integer>(),new StackImpl<Integer>().push(e).pop());
    }
}

