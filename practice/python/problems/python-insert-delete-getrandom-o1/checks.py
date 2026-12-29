from check_helpers import PracticeChecks
from solution import RandomizedSet


class Checks(PracticeChecks):
    def test_set_operations(self):
        values = RandomizedSet()
        self.expect(False, values.remove(7))
        self.expect(True, values.insert(7))
        self.expect(False, values.insert(7))
        self.expect(7, values.get_random())
        self.expect(True, values.insert(-4))
        self.expect(True, values.insert(9))
        self.assertIn(values.get_random(), {7, -4, 9})
        self.expect(True, values.remove(7))
        self.expect(True, values.remove(9))
        self.expect(False, values.remove(9))
        self.expect(-4, values.get_random())
        self.expect(True, values.remove(-4))
        self.expect(True, values.insert(9))
        self.expect(9, values.get_random())
