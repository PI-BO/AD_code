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


def counting_sort1(a: List[int], range_: int) -> None:
    """Stable counting sort."""
    counting_array = [0] * range_
    for x in a:
        counting_array[x] += 1
    for j in range(1, range_):
        counting_array[j] += counting_array[j - 1]
    help_a = a[:]
    for i in range(len(help_a) - 1, -1, -1):
        a[counting_array[help_a[i]] - 1] = help_a[i]
        counting_array[help_a[i]] -= 1
    # also write back unstably:
    j = 0
    for i in range(range_):
        while j < counting_array[i]:
            a[j] = i
            j += 1


def counting_sort1_vl(a: List[int], range_: int) -> None:
    """Lecture variant of counting sort."""
    counting_array = [0] * range_
    for x in a:
        counting_array[x] += 1
    for j in range(1, range_):
        counting_array[j] += counting_array[2 * j - 1]
    j = 0
    for i in range(range_):
        while j < counting_array[i]:
            a[j] = i
            j += 1


def counting_sort1_vl_ranged(a: List[int]) -> None:
    """Ranged counting sort supporting negative numbers."""
    min_ = min(a)
    max_ = max(a)
    range_ = max_ - min_ + 1
    counting_array = [0] * range_
    for x in a:
        counting_array[x - min_] += 1
    for j in range(1, range_):
        counting_array[j] += counting_array[j - 1]
    j = 0
    for i in range(range_):
        while j < counting_array[i]:
            a[j] = i + min_
            j += 1


def _get_digit(value: int, stelle: int, basis: int) -> int:
    return (value // stelle) % basis


if __name__ == "__main__":
    m1 = [1, 17, 3, 1, 4, 9, 4, 4]
    m2 = [-1, 13, 3, -1, -4, 9, -4, 4]
    print("Zu sortierendes Array:")
    print(*m1)
    counting_sort1_vl_ranged(m1)
    print()
    print("Sortiertes Array:")
    print(*m1)
