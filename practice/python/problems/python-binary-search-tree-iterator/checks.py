from check_helpers import PracticeChecks, tree
from solution import BSTIterator


class Checks(PracticeChecks):
    def test_iterator(self):
        iterator = BSTIterator(tree(7, tree(3), tree(15, tree(9), tree(20))))
        for value in [3, 7, 9, 15, 20]:
            self.expect(True, iterator.has_next())
            self.expect(True, iterator.has_next())
            self.expect(value, iterator.next())
        self.expect(False, iterator.has_next())

        single = BSTIterator(tree(-2))
        self.expect(True, single.has_next())
        self.expect(-2, single.next())
        self.expect(False, single.has_next())
        self.expect(False, BSTIterator(None).has_next())
