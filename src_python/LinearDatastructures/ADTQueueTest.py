# ADTQueueTest.py
# Mirror of ADTQueueTest.java - the Java source was entirely commented out.
# The test below mirrors the intent using Python's unittest framework.

# import unittest
# from LinearDatastructures.QueueImpl import QueueImpl
#
# class ADTQueueTest(unittest.TestCase):
#     def test_queues_adt_specification(self):
#         e = 324
#
#         # Test is_empty
#         self.assertTrue(QueueImpl().is_empty())
#         self.assertFalse(QueueImpl().enqueue(e).is_empty())
#
#         # Test enqueue
#         self.assertEqual(e, QueueImpl().enqueue(e).front())
#
#     def test_dequeue_on_create(self):
#         with self.assertRaises(Exception):
#             QueueImpl().dequeue()
#
#     def test_front_on_create(self):
#         with self.assertRaises(Exception):
#             QueueImpl().front()
