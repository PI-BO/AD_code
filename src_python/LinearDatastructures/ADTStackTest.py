# ADTStackTest.py - mirrors ADTStackTest.java
import unittest
from LinearDatastructures.StackImpl import StackImpl


class ADTStackTest(unittest.TestCase):
    def test_stacks_adt_specification(self):
        e = 324

        # Test is_empty
        self.assertTrue(StackImpl().is_empty())
        self.assertFalse(StackImpl().push(e).is_empty())

        # Test top
        self.assertEqual(e, StackImpl().push(e).top())

        # Test pop
        self.assertEqual(StackImpl(), StackImpl().push(e).pop())

    def test_pop_on_create(self):
        with self.assertRaises(Exception):
            StackImpl().pop()

    def test_top_on_create(self):
        with self.assertRaises(Exception):
            StackImpl().top()

    def test_equality(self):
        e = 324
        self.assertEqual(StackImpl().push(e), StackImpl().push(324))
        self.assertNotEqual(StackImpl().push(4), StackImpl().push(e))
        self.assertNotEqual(StackImpl(), StackImpl().push(e))


if __name__ == "__main__":
    unittest.main()
