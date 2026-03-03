from typing import List


def _counting_sort(a: List[int], stelle: int, basis: int) -> None:
    counting_array = [0] * basis
    for x in a:
        digit = _get_digit(x, stelle, basis)
        counting_array[digit] += 1
    for j in range(1, basis):
        counting_array[j] += counting_array[j - 1]
    help_a = a[:]
    for i in range(len(help_a) - 1, -1, -1):
        digit = _get_digit(a[i], stelle, basis)
        a[counting_array[digit] - 1] = help_a[i]
        counting_array[digit] -= 1


def counting_sort_stable(a: List[int], range_: int) -> None:
    counting_array = [0] * range_
    for x in a:
        counting_array[x] += 1
    for j in range(1, range_):
        counting_array[j] += counting_array[j - 1]
    help_a = a[:]
    for i in range(len(help_a) - 1, -1, -1):
        a[counting_array[help_a[i]] - 1] = help_a[i]
        counting_array[help_a[i]] -= 1


def sortiere_mit_quicksort_aus_beschreibung_trzpiot(a: List[int], begin: int, end: int) -> int:
    vergleiche_counter = 0
    swaps_counter = 0
    print(f"Aufruf von sortiereMitQuicksortAusBeschreibungTrzpiot:\nbegin = {begin} und end = {end}.")
    if end - begin <= 0:
        print("(Teil-)Array ist sortiert.")
    else:
        li = begin
        re = end
        m = (begin + end) // 2
        print(f"partitioniere nun: {a[begin:end+1]}")
        print(f"Der Index des Pivot-Elementes ist {m}. Pivot-Element ist {a[m]}")
        pivot = a[re]
        vergleiche_counter += 1
        while li <= re:
            vergleiche_counter += 1
            if a[li] < pivot:
                li += 1
            else:
                a[li], a[re] = a[re], a[li]
                swaps_counter += 1
                li += 1
                re -= 1
            vergleiche_counter += 1
            if a[re] > pivot:
                re += 1
        print(f"partitionierter Teil ist nun: {a[begin:end+1]}")
        vergleiche_counter += (
            sortiere_mit_quicksort_aus_beschreibung_trzpiot(a, begin, re)
            + sortiere_mit_quicksort_aus_beschreibung_trzpiot(a, li, end)
        )
    print(f"Anzahl Elementvergleiche für Aufruf mit: begin = {begin} und end = {end}: {vergleiche_counter}")
    return swaps_counter


def sortiere_mit_quicksort_aus_beschreibung(a: List[int], begin: int, end: int) -> int:
    vergleiche_counter = 0
    swaps_counter = 0
    print(f"Aufruf von sortiereMitQuicksortAusBeschreibung:\nbegin = {begin} und end = {end}.")
    if end - begin <= 0:
        print("(Teil-)Array ist sortiert.")
    else:
        li = begin
        re = end
        m = (begin + end) // 2
        print(f"partitioniere nun: {a[begin:end+1]}")
        print(f"Der Index des Pivot-Elementes ist {m}. Pivot-Element ist {a[m]}")
        pivot = a[m]
        vergleiche_counter += 1
        while li <= re:
            vergleiche_counter += 1
            while a[li] < pivot:
                li += 1
                vergleiche_counter += 1
            vergleiche_counter += 1
            while a[re] > pivot:
                re -= 1
                vergleiche_counter += 1
            if li <= re:
                a[li], a[re] = a[re], a[li]
                li += 1
                re -= 1
                swaps_counter += 1
        vergleiche_counter += (
            sortiere_mit_quicksort_aus_beschreibung(a, begin, re)
            + sortiere_mit_quicksort_aus_beschreibung(a, li, end)
        )
    print(f"partitionierter Teil ist nun: {a[begin:end+1]}")
    print(f"Anzahl Elementvergleiche für Aufruf mit: begin = {begin} und end = {end}: {vergleiche_counter}")
    return vergleiche_counter


def sortiere_mit_quick_sort_aus_vorlesung(a: List[int], begin: int, end: int) -> int:
    print(f"Aufruf von sortiereMitQuickSortAusVorlesung:\nbegin = {begin} und end = {end}.")
    vergleiche_counter = 0
    if end - begin > 0:
        vergleiche_array = [0]
        pivot_index = _partitioniere(a, begin, end, vergleiche_array)
        vergleiche_counter += vergleiche_array[0]
        vergleiche_counter += sortiere_mit_quick_sort_aus_vorlesung(a, begin, pivot_index - 1)
        vergleiche_counter += sortiere_mit_quick_sort_aus_vorlesung(a, pivot_index + 1, end)
    return vergleiche_counter


def _partitioniere(a: List[int], left: int, right: int, vergleiche: List[int]) -> int:
    pivot_value = a[right]
    print(f"partitioniere nun: {a[left:right+1]}")
    print(f"left: {left} right:{right} pivotValue:{pivot_value}")
    i = left - 1
    for j in range(left, right):
        vergleiche[0] += 1
        if a[j] <= pivot_value:
            i += 1
            a[i], a[j] = a[j], a[i]
    a[i + 1], a[right] = a[right], a[i + 1]
    print(f"partitionierter Teil ist nun: {a[left:right+1]}")
    return i + 1


def sortiere_mit_merge_sort(a: List[int], help_a: List[int], begin: int, end: int) -> int:
    print(f"Aufruf von sortiereMitMergeSort:\nbegin = {begin} und end = {end}.")
    vergleiche_counter = 0
    if end - begin > 0:
        middle = (begin + end) // 2
        vergleiche_counter = (
            sortiere_mit_merge_sort(a, help_a, begin, middle)
            + sortiere_mit_merge_sort(a, help_a, middle + 1, end)
        )
        vergleiche_counter += _merge(a, help_a, begin, middle, end)
        print(f"left: {begin} end:{end} middle:{middle}")
        print(f"Gemergter Teil ist nun: {a[begin:end]}")
    print(f"Anzahl Elementvergleiche für Aufruf mit: begin = {begin} und end = {end}: {vergleiche_counter}")
    return vergleiche_counter


def _merge(a: List[int], help_a: List[int], left: int, middle: int, right: int) -> int:
    vergleiche_counter = 0
    left_part_index = left
    right_part_index = middle + 1
    merged_index = left
    for j in range(left, right + 1):
        help_a[j] = a[j]
    while left_part_index <= middle and right_part_index <= right:
        if help_a[left_part_index] < help_a[right_part_index]:
            a[merged_index] = help_a[left_part_index]
            left_part_index += 1
        else:
            a[merged_index] = help_a[right_part_index]
            right_part_index += 1
        merged_index += 1
        vergleiche_counter += 1
    while left_part_index <= middle:
        a[merged_index] = help_a[left_part_index]
        left_part_index += 1
        merged_index += 1
    while right_part_index <= right:
        a[merged_index] = help_a[right_part_index]
        right_part_index += 1
        merged_index += 1
    return vergleiche_counter


def merge_parts(a: List[int], helpa: List[int], left: int, middle: int, right: int) -> int:
    for i in range(left, right + 1):
        helpa[i] = a[i]
    vergleiche_counter = 0
    i = left
    j = middle + 1
    k = left
    while i <= middle and j <= right:
        if helpa[i] < helpa[j]:
            a[k] = helpa[i]
            i += 1
        else:
            a[k] = helpa[j]
            j += 1
        k += 1
        vergleiche_counter += 1
    while i <= middle:
        a[k] = helpa[i]
        k += 1
        i += 1
    while j <= right:
        a[k] = helpa[k]
        k += 1
        j += 1
    return vergleiche_counter


def radix_sort(a: List[int]) -> List[int]:
    for stelle in range(1, 1000000001, 1):
        if stelle > 1000000000:
            break
        _counting_sort(a, stelle, 10)
        stelle *= 10
    return a


def radix_sort1(a: List[int]) -> None:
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


def _get_digit(value: int, stelle: int, basis: int) -> int:
    return (value // stelle) % basis


def sortiere(a: List[int], begin: int, end: int) -> None:
    print(sortiere_mit_quick_sort_aus_vorlesung(a, begin, end))


if __name__ == "__main__":
    a = [40, 20, 7, 80, 60, 50, 10, 30, 17, 42]
    print("Zu sortierendes Array:")
    print(*a)
    sortiere(a, 0, len(a) - 1)
    print()
    print("Sortiertes Array:")
    print(*a)
