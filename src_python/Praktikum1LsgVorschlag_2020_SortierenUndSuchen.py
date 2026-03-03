from typing import List


def sortiere_mit_quicksort_aus_beschreibung(a: List[str], begin: int, end: int) -> None:
    """Quicksort for char arrays, sorts descending by default."""
    print(f"Aufruf von sortiereMitQuicksortAusBeschreibung:\nbegin = {begin} und end = {end}.")
    if end - begin <= 0:
        print("(Teil-)Array ist sortiert.")
    else:
        li = begin
        re = end
        m = (begin + end) // 2
        print(f"partitioniere nun: {a[begin:end+1]}")
        print(f"Der Index des Pivot-Elementes ist {m}. Pivot-Element ist {a[m]}")
        pivot = ord(a[m])
        while li <= re:
            while ord(a[li]) > pivot:  # ">" for descending order
                li += 1
            while ord(a[re]) < pivot:  # "<" for descending order
                re -= 1
            if li <= re:
                a[li], a[re] = a[re], a[li]
                li += 1
                re -= 1
        print(f"partitionierter Teil ist nun: {a[begin:end+1]}")
        sortiere_mit_quicksort_aus_beschreibung(a, begin, re)
        sortiere_mit_quicksort_aus_beschreibung(a, li, end)


def sortiere_mit_quick_sort_aus_vorlesung(a: List[str], begin: int, end: int) -> None:
    """Quicksort (lecture variant) for char arrays."""
    print(f"Aufruf von sortiereMitQuickSortAusVorlesung:\nbegin = {begin} und end = {end}.")
    if end - begin > 0:
        pivot_index = _partitioniere(a, begin, end)
        sortiere_mit_quick_sort_aus_vorlesung(a, begin, pivot_index - 1)
        sortiere_mit_quick_sort_aus_vorlesung(a, pivot_index + 1, end)


def _partitioniere(a: List[str], left: int, right: int) -> int:
    pivot_value = _choose_pivot(a, left, right)
    print(f"partitioniere nun: {a[left:right+1]}")
    print(f"left: {left} right:{right} pivotValue:{pivot_value}")
    i = left - 1
    for j in range(left, right):
        if ord(a[j]) >= pivot_value:  # ">=" for descending order
            i += 1
            _swap(a, i, j)
    _swap(a, i + 1, right)
    print(f"partitionierter Teil ist nun: {a[left:right+1]}")
    return i + 1


def _swap(a: List[str], i: int, j: int) -> None:
    print(f"swap {a[i]} {a[j]}")
    a[i], a[j] = a[j], a[i]


def _choose_pivot(a: List[str], left: int, right: int) -> int:
    return ord(a[right])


def sortiere_mit_merge_sort(a: List[str], help_a: List[str], begin: int, end: int) -> None:
    """Merge sort for char arrays, sorts descending."""
    print(f"Aufruf von sortiereMitMergeSort:\nbegin = {begin} und end = {end}.")
    if end - begin > 0:
        middle = (begin + end) // 2
        sortiere_mit_merge_sort(a, help_a, begin, middle)
        sortiere_mit_merge_sort(a, help_a, middle + 1, end)
        _merge_parts(a, begin, middle, end, help_a)
        print(f"left: {begin} end:{end} middle:{middle}")
        print(f"Gemergter Teil ist nun: {a[begin:end]}")


def _merge_parts(a: List[str], left: int, middle: int, right: int, helpa: List[str]) -> None:
    for i in range(left, right + 1):
        helpa[i] = a[i]
    i = left
    j = middle + 1
    k = left
    while i <= middle and j <= right:
        if ord(helpa[i]) >= ord(helpa[j]):  # ">=" for descending order
            a[k] = helpa[i]
            i += 1
        else:
            a[k] = helpa[j]
            j += 1
        k += 1
    while i <= middle:
        a[k] = helpa[i]
        k += 1
        i += 1
    while j < right:
        a[k] = helpa[j]
        k += 1
        j += 1


def sortiere(a: List[str], begin: int, end: int) -> None:
    sortiere_mit_merge_sort(a, [''] * len(a), begin, end)


def binary_search_rec_reverse(A: List[int], searchvalue: int, bottom: int, top: int) -> int:
    """Recursive binary search on descending sorted array."""
    if top < bottom:
        if A[top] == searchvalue:
            return top
        else:
            return -1
    mid = bottom + (top - bottom) // 2
    if A[mid] < searchvalue:  # ">" for ascending instead of descending
        return binary_search_rec_reverse(A, searchvalue, bottom, mid - 1)
    else:
        return binary_search_rec_reverse(A, searchvalue, mid + 1, top)


if __name__ == "__main__":
    a = list('zbkgxvrtmy')
    print("Zu sortierendes Array:")
    print(' '.join(a))
    sortiere(a, 0, len(a) - 1)
    print("Sortiertes Array:")
    print(' '.join(a))

    search_array = [99, 90, 79, 75, 70, 60, 55, 37, 23, 17, 16, 9, 8, 6, 5, 1]
    searchvalue = 5
    found_position = binary_search_rec_reverse(search_array, searchvalue, 0, len(search_array) - 1)
    print()
    if found_position == -1:
        print(f"searchvalue {searchvalue} nicht gefunden")
    else:
        print(f"searchvalue {searchvalue} an Position {found_position} gefunden!")
