from typing import List
import random

CHAR_OFFSET_SMALL_LETTER_A = 97


def radix_sort(input_: List[int]) -> List[int]:
    """Sort integers using radix sort, LSD first."""
    for place in range(1, 1000000001):
        if place > 1000000000:
            break
        input_ = _counting_sort(input_, place)
        place *= 10
    return input_


def radix_sort_for_strings(input_: List[str]) -> List[str]:
    """Sort fixed-length strings using radix sort."""
    for i in range(len(input_)):
        input_[i] = input_[i][:6]
        print(input_[i])
    for char_index in range(5, -1, -1):
        input_ = _counting_sort_for_strings(input_, char_index)
    return input_


def _counting_sort(input_: List[int], place: int) -> List[int]:
    out = [0] * len(input_)
    count = [0] * 10
    for x in input_:
        digit = _get_digit(x, place)
        count[digit] += 1
    for i in range(1, len(count)):
        count[i] += count[i - 1]
    for i in range(len(input_) - 1, -1, -1):
        digit = _get_digit(input_[i], place)
        out[count[digit] - 1] = input_[i]
        count[digit] -= 1
    return out


def _counting_sort_for_strings(input_: List[str], char_index: int) -> List[str]:
    out = [None] * len(input_)
    count = [0] * 26
    for s in input_:
        char_at = _get_char_at_index(s, char_index)
        count[char_at - CHAR_OFFSET_SMALL_LETTER_A] += 1
    for i in range(1, len(count)):
        count[i] += count[i - 1]
    for i in range(len(input_) - 1, -1, -1):
        char_at = _get_char_at_index(input_[i], char_index)
        out[count[char_at - CHAR_OFFSET_SMALL_LETTER_A] - 1] = input_[i]
        count[char_at - CHAR_OFFSET_SMALL_LETTER_A] -= 1
    return out


def counting_sort_for_chars(input_: List[str]) -> List[str]:
    """Sort single characters using counting sort."""
    out = [None] * len(input_)
    count = [0] * 26
    for c in input_:
        count[ord(c) - CHAR_OFFSET_SMALL_LETTER_A] += 1
    for i in range(1, len(count)):
        count[i] += count[i - 1]
    for i in range(len(input_) - 1, -1, -1):
        out[count[ord(input_[i]) - CHAR_OFFSET_SMALL_LETTER_A] - 1] = input_[i]
        count[ord(input_[i]) - CHAR_OFFSET_SMALL_LETTER_A] -= 1
    return out


def _get_digit(value: int, digit_place: int) -> int:
    return (value // digit_place) % 10


def _get_char_at_index(value: str, char_index: int) -> int:
    return ord(value[char_index])


if __name__ == "__main__":
    test = [40, 20, 7, 80, 60, 50, 10, 30, 17, 42]
    m1 = list('zmmm' + 'zsssb' + 'cfd')
    m2 = ["zakari", "meiers", "mayers", "mueler", "zecher", "schmid", "schulz", "schmit"]

    import time
    start = time.time()
    m1 = counting_sort_for_chars(m1)
    test = radix_sort(test)
    m2 = radix_sort_for_strings(m2)
    end = time.time()

    for i in test:
        print(i)
    for c in m1:
        print(c)
    for s in m2:
        print(s)
    print(f"{(end - start) * 1000:.0f} ms")
