from typing import List


def main() -> None:
    a = [99, 0, 33, 27, 87, 80, 65, 77, 39, 88]
    print(f"Zu sortierendes Array: {a}")
    merge_sort(a, 0, len(a) - 1)
    print("Sortiertes Array:")
    print(*a)


def merge_sort(input_array: List[int], left: int, right: int) -> None:
    input_length = len(input_array)
    if input_length < 2:
        return
    mid_index = (right + left) // 2
    left_half = input_array[:mid_index]
    right_half = input_array[mid_index:]

    merge_sort(left_half, left, mid_index)
    merge_sort(right_half, left, input_length)

    print(f"Aufruf von sortiereMitMergeSort mit begin= {left} und End={right}")
    print(f"Zu sortierender  Array{input_array[left:right]}")

    _sortiere(input_array, left_half, right_half)
    print(f"Gemergender Array{input_array}")


def _sortiere(input_array: List[int], left_half: List[int], right_half: List[int]) -> None:
    left_size = len(left_half)
    right_size = len(right_half)
    i = j = k = 0
    while i < left_size and j < right_size:
        if left_half[i] > right_half[j]:
            input_array[k] = left_half[i]
            i += 1
        else:
            input_array[k] = right_half[j]
            j += 1
        k += 1
    while i < left_size:
        input_array[k] = left_half[i]
        i += 1
        k += 1
    while j < right_size:
        input_array[k] = right_half[j]
        j += 1
        k += 1


if __name__ == "__main__":
    main()
