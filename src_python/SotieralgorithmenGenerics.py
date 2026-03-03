from enum import Enum, auto
from typing import List, TypeVar, Generic

T = TypeVar('T')

verbose = False


class SortAlgorithm(Enum):
    BUBBLESORT = auto()
    INSERTIONSORT = auto()
    SELECTIONSORT = auto()
    MERGESORT = auto()
    THREEWAYMERGESORT = auto()
    QUICKSORT = auto()
    QUICKSORT_AUS_BESCHREIBUNG = auto()
    QUICKSORT_AUS_VORLESUNG = auto()
    COUNTINGSORTINSTABIL = auto()
    COUNTINGSORT = auto()
    RADIXSORT = auto()
    RADIXSORTINLINE = auto()
    BUCKETSORT = auto()


class SotieralgorithmenGenerics:
    """Generic sorting algorithms using Python's comparison operators (equivalent to Java's Comparable)."""

    def bubble_sort(self, a: list) -> None:
        j = 0
        swapped = True
        while swapped:
            swapped = False
            for i in range(len(a) - 1 - j):
                if a[i] < a[i + 1]:  # Note: Java version sorts descending here
                    a[i], a[i + 1] = a[i + 1], a[i]
                    swapped = True
            j += 1

    def bubble_sort_for(self, a: list) -> None:
        for i in range(len(a) - 1):
            for j in range(len(a) - 1 - i):
                if a[j] > a[j + 1]:
                    a[j], a[j + 1] = a[j + 1], a[j]

    def insertion_sort(self, a: list) -> None:
        for i in range(1, len(a)):
            to_insert = a[i]
            decreasing_index = i - 1
            while decreasing_index >= 0 and to_insert < a[decreasing_index]:
                a[decreasing_index + 1] = a[decreasing_index]
                decreasing_index -= 1
            a[decreasing_index + 1] = to_insert

    def selection_sort(self, a: list) -> None:
        for i in range(len(a) - 1):
            min_element_index = i
            for j in range(i + 1, len(a)):
                if a[j] < a[min_element_index]:
                    min_element_index = j
            a[i], a[min_element_index] = a[min_element_index], a[i]

    def merge_sort(self, a: list) -> None:
        helpa = a[:]
        self._do_merge_sort(a, 0, len(a) - 1, helpa)

    def _do_merge_sort(self, a: list, left: int, right: int, helpa: list) -> None:
        if right - left > 0:
            middle = (left + right) // 2
            self._do_merge_sort(a, left, middle, helpa)
            self._do_merge_sort(a, middle + 1, right, helpa)
            self.merge_parts(a, left, middle, right, helpa)

    def sortiere_mit_quicksort(self, a: list, min_: int, max_: int) -> None:
        if verbose:
            print(f"Aufruf von sortiereMitQuicksort min = {min_} und max = {max_}.")
        if max_ - min_ <= 0:
            if verbose:
                print("Array ist sortiert.")
        else:
            li = min_
            re = max_
            m = (min_ + max_) // 2
            while li <= re:
                while a[li] < a[m]:
                    li += 1
                while a[re] > a[m]:
                    re -= 1
                if li <= re:
                    a[li], a[re] = a[re], a[li]
                    li += 1
                    re -= 1
            self.sortiere_mit_quicksort(a, min_, re)
            self.sortiere_mit_quicksort(a, li, max_)

    def sortiere_mit_quicksort_aus_beschreibung(self, a: list, begin: int, end: int) -> None:
        if verbose:
            print(f"Aufruf von sortiereMitQuicksortAusBeschreibung:\nbegin = {begin} und end = {end}.")
        if end - begin <= 0:
            if verbose:
                print("(Teil-)Array ist sortiert.")
        else:
            li = begin
            re = end
            m = (begin + end) // 2
            pivot = a[m]
            while a[li] < pivot:
                li += 1
            while a[re] > pivot:
                re -= 1
            if li <= re:
                a[li], a[re] = a[re], a[li]
                li += 1
                re -= 1
            self.sortiere_mit_quicksort_aus_beschreibung(a, begin, re)
            self.sortiere_mit_quicksort_aus_beschreibung(a, li, end)

    def sortiere_mit_quick_sort_aus_vorlesung(self, a: list, begin: int, end: int) -> None:
        if end - begin > 0:
            pivot_index = self._partitioniere(a, begin, end)
            self.sortiere_mit_quick_sort_aus_vorlesung(a, begin, pivot_index - 1)
            self.sortiere_mit_quick_sort_aus_vorlesung(a, pivot_index + 1, end)

    def _partitioniere(self, a: list, left: int, right: int) -> int:
        pivot_value = a[right]
        i = left - 1
        for j in range(left, right):
            if a[j] <= pivot_value:
                i += 1
                a[i], a[j] = a[j], a[i]
        a[i + 1], a[right] = a[right], a[i + 1]
        return i + 1

    def sortiere_mit_merge_sort(self, a: list, help_a: list, begin: int, end: int) -> None:
        if end - begin > 0:
            middle = (begin + end) // 2
            self.sortiere_mit_merge_sort(a, help_a, begin, middle)
            self.sortiere_mit_merge_sort(a, help_a, middle + 1, end)
            self.merge_parts(a, begin, middle, end, help_a)

    def merge_parts(self, a: list, left_end: int, middle: int, right_end: int, help_a: list) -> None:
        for i in range(left_end, right_end + 1):
            help_a[i] = a[i]
        left_index = left_end
        right_index = middle + 1
        out_index = left_end
        while left_index <= middle and right_index <= right_end:
            if help_a[left_index] < help_a[right_index]:
                a[out_index] = help_a[left_index]
                left_index += 1
            else:
                a[out_index] = help_a[right_index]
                right_index += 1
            out_index += 1
        while left_index <= middle:
            a[out_index] = help_a[left_index]
            out_index += 1
            left_index += 1
        while right_index <= right_end:
            a[out_index] = help_a[out_index]
            out_index += 1
            right_index += 1

    def sortiere_mit_3way_merge_sort(self, a: list, help_a: list, begin: int, end: int) -> None:
        if end - begin > 0:
            left_middle = begin + (end - begin) // 3
            right_middle = begin + 2 * (end - begin) // 3
            self.sortiere_mit_3way_merge_sort(a, help_a, begin, left_middle)
            self.sortiere_mit_3way_merge_sort(a, help_a, left_middle + 1, right_middle)
            self.sortiere_mit_3way_merge_sort(a, help_a, right_middle + 1, end)
            self._merge_3way(a, help_a, begin, left_middle, right_middle, end)

    def _merge_3way(self, a: list, help_a: list, left: int, left_middle: int, right_middle: int, right: int) -> None:
        left_part_index = left
        middle_part_index = left_middle + 1
        right_part_index = right_middle + 1
        merged_index = left
        for j in range(left, right + 1):
            help_a[j] = a[j]
        while left_part_index <= left_middle and middle_part_index <= right_middle and right_part_index <= right:
            if help_a[left_part_index] < help_a[middle_part_index] and help_a[left_part_index] < help_a[right_part_index]:
                a[merged_index] = help_a[left_part_index]
                left_part_index += 1
            elif help_a[middle_part_index] < help_a[right_part_index]:
                a[merged_index] = help_a[middle_part_index]
                middle_part_index += 1
            else:
                a[merged_index] = help_a[right_part_index]
                right_part_index += 1
            merged_index += 1
        while left_part_index <= left_middle and middle_part_index <= right_middle:
            if help_a[left_part_index] < help_a[middle_part_index]:
                a[merged_index] = help_a[left_part_index]
                left_part_index += 1
            else:
                a[merged_index] = help_a[middle_part_index]
                middle_part_index += 1
            merged_index += 1
        while left_part_index <= left_middle and right_part_index <= right:
            if help_a[left_part_index] < help_a[right_part_index]:
                a[merged_index] = help_a[left_part_index]
                left_part_index += 1
            else:
                a[merged_index] = help_a[right_part_index]
                right_part_index += 1
            merged_index += 1
        while middle_part_index <= right_middle and right_part_index <= right:
            if help_a[middle_part_index] < help_a[right_part_index]:
                a[merged_index] = help_a[middle_part_index]
                middle_part_index += 1
            else:
                a[merged_index] = help_a[right_part_index]
                right_part_index += 1
            merged_index += 1
        while left_part_index <= left_middle:
            a[merged_index] = help_a[left_part_index]
            left_part_index += 1
            merged_index += 1
        while middle_part_index <= right_middle:
            a[merged_index] = help_a[middle_part_index]
            middle_part_index += 1
            merged_index += 1
        while right_part_index <= right:
            a[merged_index] = help_a[right_part_index]
            right_part_index += 1
            merged_index += 1

    def sortiere_mit_counting_sort_instabil(self, a: List[int], range_: int) -> None:
        counts = [0] * range_
        for x in a:
            counts[x] += 1
        for j in range(1, range_):
            counts[j] += counts[j - 1]
        j = 0
        for i in range(range_):
            while j < counts[i]:
                a[j] = i
                j += 1

    @staticmethod
    def sortiere_mit_counting_sort_stabil(a: List[int], range_: int) -> None:
        counting_array = [0] * range_
        for x in a:
            counting_array[x] += 1
        for j in range(1, range_):
            counting_array[j] += counting_array[j - 1]
        help_a = a[:]
        for k in range(len(help_a) - 1, -1, -1):
            a[counting_array[help_a[k]] - 1] = help_a[k]
            counting_array[help_a[k]] -= 1

    @staticmethod
    def _sortiere_mit_counting_sort_fuer_stelle(a: List[int], stelle: int, basis: int) -> None:
        counting_array = [0] * basis
        for x in a:
            digit = SotieralgorithmenGenerics._get_digit(x, stelle, basis)
            counting_array[digit] += 1
        for j in range(1, basis):
            counting_array[j] += counting_array[j - 1]
        help_a = a[:]
        for i in range(len(help_a) - 1, -1, -1):
            digit = SotieralgorithmenGenerics._get_digit(help_a[i], stelle, basis)
            a[counting_array[digit] - 1] = help_a[i]
            counting_array[digit] -= 1

    @staticmethod
    def sortiere_mit_radix_sort(input_: List[int], basis: int) -> List[int]:
        max_ = int(SotieralgorithmenGenerics._get_max(input_)) + 1
        stelle = 1
        while stelle <= max_:
            SotieralgorithmenGenerics._sortiere_mit_counting_sort_fuer_stelle(input_, stelle, basis)
            stelle *= 10
        return input_

    def sortiere_mit_radix_sort_inline(self, a: List[int]) -> None:
        n = len(a)
        m = a[0]
        exp = 1
        b = [0] * 10
        for i in range(1, n):
            if a[i] > m:
                m = a[i]
        while m // exp > 0:
            bucket = [0] * 10
            for i in range(n):
                bucket[(a[i] // exp) % 10] += 1
            for i in range(1, 10):
                bucket[i] += bucket[i - 1]
            for i in range(n - 1, -1, -1):
                b[bucket[(a[i] // exp) % 10] - 1] = a[i]
                bucket[(a[i] // exp) % 10] -= 1
            for i in range(n):
                a[i] = b[i]
            exp *= 10

    @staticmethod
    def _get_max(input_: List[int]) -> int:
        return max(input_)

    @staticmethod
    def _get_digit(value: int, stelle: int, basis: int) -> int:
        return (value // stelle) % basis

    def sortiere(self, a: list, begin: int, end: int, mysortalg: SortAlgorithm) -> None:
        b = [int(x) for x in a]
        if mysortalg == SortAlgorithm.BUBBLESORT:
            self.bubble_sort_for(a)
        elif mysortalg == SortAlgorithm.SELECTIONSORT:
            self.selection_sort(a)
        elif mysortalg == SortAlgorithm.INSERTIONSORT:
            self.insertion_sort(a)
        elif mysortalg == SortAlgorithm.MERGESORT:
            self.merge_sort(a)
        elif mysortalg == SortAlgorithm.THREEWAYMERGESORT:
            self.sortiere_mit_3way_merge_sort(a, a[:], begin, end)
        elif mysortalg == SortAlgorithm.QUICKSORT:
            self.sortiere_mit_quicksort(a, begin, end)
        elif mysortalg == SortAlgorithm.QUICKSORT_AUS_BESCHREIBUNG:
            self.sortiere_mit_quicksort_aus_beschreibung(a, begin, end)
        elif mysortalg == SortAlgorithm.QUICKSORT_AUS_VORLESUNG:
            self.sortiere_mit_quick_sort_aus_vorlesung(a, begin, end)
        elif mysortalg == SortAlgorithm.COUNTINGSORTINSTABIL:
            self.sortiere_mit_counting_sort_instabil(b, self._get_max(b) + 1)
        elif mysortalg == SortAlgorithm.COUNTINGSORT:
            self.sortiere_mit_counting_sort_stabil(b, self._get_max(b) + 1)
        elif mysortalg == SortAlgorithm.RADIXSORT:
            self.sortiere_mit_radix_sort(b, 10)
        elif mysortalg == SortAlgorithm.RADIXSORTINLINE:
            self.sortiere_mit_radix_sort_inline(b)


if __name__ == "__main__":
    global_test_array = [99, 0, 33, 27, 87, 80, 65, 77, 39, 88]
    sorted_global_test_array = [0, 27, 33, 39, 65, 77, 80, 87, 88, 99]
    print(f"{global_test_array}    ----- Zu sortierendes Array.")
    sorter = SotieralgorithmenGenerics()
    for alg in SortAlgorithm:
        test_array_copy = global_test_array[:]
        sorter.sortiere(test_array_copy, 0, len(test_array_copy) - 1, alg)
        print(f"{test_array_copy}    ----- Sortiertes Array, mit {alg.name}")
        if test_array_copy != sorted_global_test_array:
            print(f"Fehler bei {alg.name}")
