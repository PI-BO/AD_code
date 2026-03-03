from enum import Enum, auto
from typing import List


class SortAlgorithm(Enum):
    BUBBLESORT = auto()
    INSERTIONSORT = auto()
    SELECTIONSORT = auto()
    MERGESORT = auto()
    MERGESORTMITCOUNTERS = auto()
    THREEWAYMERGESORT = auto()
    QUICKSORT = auto()
    QUICKSORT_AUS_BESCHREIBUNG = auto()
    QUICKSORT_AUS_VORLESUNG = auto()
    COUNTINGSORTINSTABIL = auto()
    COUNTINGSORT = auto()
    RADIXSORT = auto()
    RADIXSORTINLINE = auto()
    BUCKETSORT = auto()
    NATURALMERGESORT = auto()


verbose = True


def _swap(a: List[int], i: int, j: int) -> None:
    if verbose:
        print(f"swap {a[i]} {a[j]}")
    a[i], a[j] = a[j], a[i]


def bubble_sort(a: List[int]) -> None:
    j = 0
    swapped = True
    while swapped:
        swapped = False
        for i in range(len(a) - 1 - j):
            if a[i] > a[i + 1]:
                _swap(a, i, i + 1)
                swapped = True
        j += 1


def bubble_sort_for(a: List[int]) -> None:
    for i in range(len(a) - 1):
        for j in range(len(a) - 1 - i):
            if a[j] > a[j + 1]:
                _swap(a, j, j + 1)


def insertion_sort(a: List[int]) -> None:
    for i in range(1, len(a)):
        to_insert = a[i]
        decreasing_index = i - 1
        while decreasing_index >= 0 and to_insert < a[decreasing_index]:
            a[decreasing_index + 1] = a[decreasing_index]
            decreasing_index -= 1
        a[decreasing_index + 1] = to_insert


def selection_sort(a: List[int]) -> None:
    for i in range(len(a) - 1):
        min_element_index = i
        for j in range(i + 1, len(a)):
            if a[j] < a[min_element_index]:
                min_element_index = j
        _swap(a, i, min_element_index)


def merge_sort(a: List[int]) -> None:
    helpa = [0] * len(a)
    _do_merge_sort(a, 0, len(a) - 1, helpa)


def _do_merge_sort(a: List[int], left: int, right: int, helpa: List[int]) -> None:
    if right - left > 0:
        middle = (left + right) // 2
        _do_merge_sort(a, left, middle, helpa)
        _do_merge_sort(a, middle + 1, right, helpa)
        merge_parts(a, left, middle, right, helpa)


def sortiere_mit_quicksort(a: List[int], min_: int, max_: int) -> None:
    if verbose:
        print(f"Aufruf von sortiereMitQuicksort min = {min_} und max = {max_}.")
    if max_ - min_ <= 0:
        if verbose:
            print("Array ist sortiert.")
    else:
        li = min_
        re = max_
        m = (min_ + max_) // 2
        if verbose:
            print(f"Der mittlere Index ist {m}.")
        while li <= re:
            while a[li] < a[m]:
                li += 1
            while a[re] > a[m]:
                re -= 1
            if li <= re:
                a[li], a[re] = a[re], a[li]
                li += 1
                re -= 1
        sortiere_mit_quicksort(a, min_, re)
        sortiere_mit_quicksort(a, li, max_)


def sortiere_mit_quicksort_aus_beschreibung(a: List[int], begin: int, end: int) -> None:
    if verbose:
        print(f"Aufruf von sortiereMitQuicksortAusBeschreibung:\nbegin = {begin} und end = {end}.")
    if end - begin <= 0:
        if verbose:
            print("(Teil-)Array ist sortiert.")
    else:
        li = begin
        re = end
        m = (begin + end) // 2
        if verbose:
            print(f"partitioniere nun: {a[begin:end+1]}")
            print(f"Der Index des Pivot-Elementes ist {m}. Pivot-Element ist {a[m]}")
        pivot = a[m]
        while li <= re:
            while a[li] < pivot:
                li += 1
            while a[re] > pivot:
                re -= 1
            if li <= re:
                a[li], a[re] = a[re], a[li]
                li += 1
                re -= 1
        if verbose:
            print(f"partitionierter Teil ist nun: {a[begin:end+1]}")
        sortiere_mit_quicksort_aus_beschreibung(a, begin, re)
        sortiere_mit_quicksort_aus_beschreibung(a, li, end)


def sortiere_mit_quick_sort_aus_vorlesung(a: List[int], begin: int, end: int) -> None:
    if verbose:
        print(f"Aufruf von sortiereMitQuickSortAusVorlesung:\nbegin = {begin} und end = {end}.")
    if end - begin > 0:
        pivot_index = _partitioniere(a, begin, end)
        sortiere_mit_quick_sort_aus_vorlesung(a, begin, pivot_index - 1)
        sortiere_mit_quick_sort_aus_vorlesung(a, pivot_index + 1, end)


def _partitioniere(a: List[int], left: int, right: int) -> int:
    pivot_value = _choose_pivot(a, left, right)
    if verbose:
        print(f"partitioniere nun: {a[left:right+1]}")
        print(f"left: {left} right:{right} pivotValue:{pivot_value}")
    i = left - 1
    for j in range(left, right):
        if a[j] <= pivot_value:
            i += 1
            _swap(a, i, j)
    _swap(a, i + 1, right)
    if verbose:
        print(f"partitionierter Teil ist nun: {a[left:right+1]}")
    return i + 1


def _choose_pivot(a: List[int], left: int, right: int) -> int:
    return a[right]


def sortiere_mit_merge_sort(a: List[int], help_a: List[int], begin: int, end: int) -> None:
    if end - begin > 0:
        middle = (begin + end) // 2
        sortiere_mit_merge_sort(a, help_a, begin, middle)
        sortiere_mit_merge_sort(a, help_a, middle + 1, end)
        if verbose:
            print(f"Aufruf von sortiereMitMergeSort mit begin = {begin} und end = {end}.")
            print(f"Zu mergender Teil ist: {a[begin:end+1]}")
        merge_parts(a, begin, middle, end, help_a)
        if verbose:
            print(f"left: {begin} end:{end} middle:{middle}")
            print(f"Gemergter Teil ist nun: {a[begin:end+1]}")


def sortiere_mit_merge_sort_counting_comparisons(a: List[int], help_a: List[int], begin: int, end: int) -> int:
    comparisons = 0
    if end - begin > 0:
        middle = (begin + end) // 2
        comparisons += sortiere_mit_merge_sort_counting_comparisons(a, help_a, begin, middle)
        comparisons += sortiere_mit_merge_sort_counting_comparisons(a, help_a, middle + 1, end)
        comparisons += merge_parts(a, begin, middle, end, help_a)
    return comparisons


def sortiere_mit_natural_merge_sort(a: List[int], help_a: List[int], begin: int, end: int) -> None:
    sorted_ = False
    while not sorted_:
        sorted_ = True
        left = begin
        while left < end:
            mid = left
            while mid < end and a[mid] <= a[mid + 1]:
                mid += 1
            if mid == end:
                break
            right = mid + 1
            while right < end and a[right] <= a[right + 1]:
                right += 1
            merge_parts(a, left, mid, right, help_a)
            sorted_ = False
            left = right + 1


def merge_parts(a: List[int], left_end: int, middle: int, right_end: int, help_a: List[int]) -> int:
    comparisons = 0
    for i in range(left_end, right_end + 1):
        help_a[i] = a[i]
    left_index = left_end
    right_index = middle + 1
    out_index = left_end
    while left_index <= middle and right_index <= right_end:
        comparisons += 1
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
        a[out_index] = help_a[right_index]
        out_index += 1
        right_index += 1
    return comparisons


def sortiere_mit_3way_merge_sort(a: List[int], help_a: List[int], begin: int, end: int) -> None:
    if end - begin > 0:
        left_middle = begin + (end - begin) // 3
        right_middle = begin + 2 * (end - begin) // 3
        sortiere_mit_3way_merge_sort(a, help_a, begin, left_middle)
        sortiere_mit_3way_merge_sort(a, help_a, left_middle + 1, right_middle)
        sortiere_mit_3way_merge_sort(a, help_a, right_middle + 1, end)
        if verbose:
            print(f"Aufruf von sortiereMit3WayMergeSort:\nbegin = {begin} und end = {end}.")
            print(f"Zu mergender Teil ist nun: {a[begin:end+1]}")
            print(f"left: {begin} end:{end} leftMiddle:{left_middle} rightMiddle:{right_middle}")
        merge_3way(a, help_a, begin, left_middle, right_middle, end)
        if verbose:
            print(f"Gemergter Teil ist nun: {a[begin:end+1]}")


def merge_3way(a: List[int], help_a: List[int], begin: int, left_middle: int, right_middle: int, end: int) -> None:
    for i in range(begin, end + 1):
        help_a[i] = a[i]
    i, j, k, out = begin, left_middle + 1, right_middle + 1, begin
    while i <= left_middle and j <= right_middle and k <= end:
        if help_a[i] <= help_a[j] and help_a[i] <= help_a[k]:
            a[out] = help_a[i]; i += 1
        elif help_a[j] <= help_a[i] and help_a[j] <= help_a[k]:
            a[out] = help_a[j]; j += 1
        else:
            a[out] = help_a[k]; k += 1
        out += 1
    while i <= left_middle and j <= right_middle:
        if help_a[i] <= help_a[j]:
            a[out] = help_a[i]; i += 1
        else:
            a[out] = help_a[j]; j += 1
        out += 1
    while i <= left_middle and k <= end:
        if help_a[i] <= help_a[k]:
            a[out] = help_a[i]; i += 1
        else:
            a[out] = help_a[k]; k += 1
        out += 1
    while j <= right_middle and k <= end:
        if help_a[j] <= help_a[k]:
            a[out] = help_a[j]; j += 1
        else:
            a[out] = help_a[k]; k += 1
        out += 1
    while i <= left_middle:
        a[out] = help_a[i]; i += 1; out += 1
    while j <= right_middle:
        a[out] = help_a[j]; j += 1; out += 1
    while k <= end:
        a[out] = help_a[k]; k += 1; out += 1


def counting_sort_instabil(a: List[int], range_: int) -> None:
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


def counting_sort_stabil(a: List[int], range_: int) -> None:
    counting_array = [0] * range_
    for x in a:
        counting_array[x] += 1
    for j in range(1, range_):
        counting_array[j] += counting_array[j - 1]
    help_a = a[:]
    for k in range(len(help_a) - 1, -1, -1):
        a[counting_array[help_a[k]] - 1] = help_a[k]
        counting_array[help_a[k]] -= 1


def _counting_sort_for_digit(a: List[int], stelle: int, basis: int) -> None:
    counting_array = [0] * basis
    for x in a:
        digit = _get_digit(x, stelle, basis)
        counting_array[digit] += 1
    for j in range(1, basis):
        counting_array[j] += counting_array[j - 1]
    help_a = a[:]
    for i in range(len(help_a) - 1, -1, -1):
        digit = _get_digit(help_a[i], stelle, basis)
        a[counting_array[digit] - 1] = help_a[i]
        counting_array[digit] -= 1


def radix_sort(input_: List[int], basis: int) -> List[int]:
    max_ = _get_max(input_) + 1
    stelle = 1
    while stelle <= max_:
        _counting_sort_for_digit(input_, stelle, basis)
        stelle *= 10
    return input_


def sortiere_mit_radix_sort_inline(a: List[int]) -> None:
    n = len(a)
    m = max(a)
    exp = 1
    b = [0] * 10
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


def _get_max(a: List[int]) -> int:
    return max(a)


def _get_digit(value: int, stelle: int, basis: int) -> int:
    return (value // stelle) % basis


def sortiere(a: List[int], begin: int, end: int, mysortalg: SortAlgorithm) -> None:
    if mysortalg == SortAlgorithm.BUBBLESORT:
        bubble_sort_for(a)
    elif mysortalg == SortAlgorithm.SELECTIONSORT:
        selection_sort(a)
    elif mysortalg == SortAlgorithm.INSERTIONSORT:
        insertion_sort(a)
    elif mysortalg == SortAlgorithm.MERGESORT:
        merge_sort(a)
    elif mysortalg == SortAlgorithm.THREEWAYMERGESORT:
        sortiere_mit_3way_merge_sort(a, [0] * len(a), begin, end)
    elif mysortalg == SortAlgorithm.QUICKSORT:
        sortiere_mit_quicksort(a, begin, end)
    elif mysortalg == SortAlgorithm.QUICKSORT_AUS_BESCHREIBUNG:
        sortiere_mit_quicksort_aus_beschreibung(a, begin, end)
    elif mysortalg == SortAlgorithm.QUICKSORT_AUS_VORLESUNG:
        sortiere_mit_quick_sort_aus_vorlesung(a, begin, end)
    elif mysortalg == SortAlgorithm.COUNTINGSORTINSTABIL:
        counting_sort_instabil(a, _get_max(a) + 1)
    elif mysortalg == SortAlgorithm.COUNTINGSORT:
        counting_sort_stabil(a, _get_max(a) + 1)
    elif mysortalg == SortAlgorithm.RADIXSORT:
        radix_sort(a, 10)
    elif mysortalg == SortAlgorithm.RADIXSORTINLINE:
        sortiere_mit_radix_sort_inline(a)
    elif mysortalg == SortAlgorithm.NATURALMERGESORT:
        sortiere_mit_natural_merge_sort(a, [0] * len(a), begin, end)
    elif mysortalg == SortAlgorithm.MERGESORTMITCOUNTERS:
        comparisons = sortiere_mit_merge_sort_counting_comparisons(a, [0] * len(a), begin, end)
        print(f"Anzahl der Vergleiche bei MergeSort: {comparisons}")
    else:
        print("Fehler: unbekannter Sortieralgorithmus.")


if __name__ == "__main__":
    global_test_array = [40, 20, 7, 80, 60, 50, 10, 30, 17, 42]
    sorted_global_test_array = sorted(global_test_array)
    print(f"{global_test_array}    ----- Zu sortierendes Array.")
    for alg in SortAlgorithm:
        test_array_copy = global_test_array[:]
        sortiere(test_array_copy, 0, len(test_array_copy) - 1, alg)
        print(f"{test_array_copy}    ----- Sortiertes Array, mit {alg.name}")
        if test_array_copy != sorted_global_test_array:
            print(f"Fehler bei {alg.name}")
