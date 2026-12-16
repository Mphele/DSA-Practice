import unittest


# Exercise 11: Find Pivot Index
#
# Source: https://leetcode.com/problems/find-pivot-index/
# Original difficulty: Easy
#
# Task:
# Given a list of integers, return its leftmost index where the sum of every
# value strictly before that index equals the sum of every value strictly
# after it. A missing side has a sum of zero. Return -1 when no such index
# exists.
#
# Examples:
#   numbers = [1, 7, 3, 6, 5, 6]
#   return 3
#
#   numbers = [1, 2, 3]
#   return -1
#
# Constraints:
# - 1 <= len(numbers) <= 10_000
# - -1_000 <= numbers[i] <= 1_000
def find_pivot_index(numbers: list[int]) -> int:

    if len(numbers)<2:
        return 0

    total=sum(numbers) 
    left = 0

    for index, item in enumerate(numbers):
        right = total - (left + item) 
        if left==right:
            return index

        left+=item 

    return -1
        
        


class FindPivotIndexTests(unittest.TestCase):
    def test_standard_case(self):
        self.assertEqual(find_pivot_index([1, 7, 3, 6, 5, 6]), 3)

    def test_no_pivot(self):
        self.assertEqual(find_pivot_index([1, 2, 3]), -1)

    def test_pivot_at_left_edge(self):
        self.assertEqual(find_pivot_index([2, 1, -1]), 0)

    def test_single_value(self):
        self.assertEqual(find_pivot_index([8]), 0)

    def test_returns_leftmost_pivot(self):
        self.assertEqual(find_pivot_index([0, 0, 0]), 0)

    def test_negative_values_and_duplicates(self):
        self.assertEqual(find_pivot_index([-1, -1, 0, 1, 1, 0]), 5)

    def test_pivot_at_right_edge(self):
        self.assertEqual(find_pivot_index([-1, 1, 4]), 2)


if __name__ == "__main__":
    unittest.main(verbosity=2)
