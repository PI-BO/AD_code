from typing import List


def main() -> None:
    array = [99, 0, 33, 27, 87, 80, 65, 77, 39, 88]
    print("Before:")
    _print_array_before(array)
    _merge_sort(array)
    print("\nAfter:")
    _print_array_after(array)


def _merge_sort(input_array: List[int]) -> None:
    if len(input_array) < 2:
        return
    mid_index = len(input_array) // 2
    linke_haelfte = input_array[:mid_index]
    rechte_haelfte = input_array[mid_index:]

    _merge_sort(linke_haelfte)
    _merge_sort(rechte_haelfte)
    _merge(input_array, linke_haelfte, rechte_haelfte)


def _merge(input_array: List[int], linke_seite: List[int], rechte_seite: List[int]) -> None:
    left_size = len(linke_seite)
    right_size = len(rechte_seite)
    i = j = k = 0
    while i < left_size and j < right_size:
        if linke_seite[i] <= rechte_seite[j]:
            input_array[k] = linke_seite[i]
            i += 1
        else:
            input_array[k] = rechte_seite[j]
            j += 1
        k += 1
    while i < left_size:
        input_array[k] = linke_seite[i]
        i += 1
        k += 1
    while j < right_size:
        input_array[k] = rechte_seite[j]
        j += 1
        k += 1


def _print_array_before(numbers: List[int]) -> None:
    for i in range(len(numbers)):
        print(numbers[i], end=' ')


def _print_array_after(numbers: List[int]) -> None:
    for i in range(len(numbers) - 1, -1, -1):
        print(numbers[i], end=' ')


if __name__ == "__main__":
    main()
