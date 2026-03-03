from typing import List


def sort(input_array: List[int], begin: int, end: int) -> None:
    if len(input_array) < 2:
        return
    mid = len(input_array) // 2
    mid_in_original_array = (end + begin) // 2 + 1
    left_half = input_array[:mid]
    right_half = input_array[mid:]

    sort(left_half, begin, mid_in_original_array - 1)
    sort(right_half, mid_in_original_array, end)

    print(f"Aufruf von sortiereMitMergeSort mit begin= {begin} und End={end}")
    print(input_array[:])

    merge(input_array, left_half, right_half)
    print(input_array[:])


def merge(arr: List[int], left_half: List[int], right_half: List[int]) -> None:
    i = j = k = 0
    while i < len(left_half) and j < len(right_half):
        if left_half[i] < right_half[j]:
            arr[k] = left_half[i]
            i += 1
        else:
            arr[k] = right_half[j]
            j += 1
        k += 1
    while i < len(left_half):
        arr[k] = left_half[i]
        i += 1
        k += 1
    while j < len(right_half):
        arr[k] = right_half[j]
        j += 1
        k += 1


if __name__ == "__main__":
    arr = [5, 1, 7, 3, 8, 0, 1, 5, 7, 2, 8, 9, -7, 4, -9, -3, 4]
    sort(arr, 0, len(arr) - 1)
    print(arr)
