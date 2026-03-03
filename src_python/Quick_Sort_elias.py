from typing import List, Tuple


def main() -> None:
    to_sort = [534, 23, 342, 0, 8, 7, 5]
    print("nach dem Sortieren")
    print(f"Anzahl der swaps:{quick_sort(to_sort, 0, len(to_sort) - 1)}")


def quick_sort(a: List[int], left: int, right: int) -> int:
    if right <= left:
        return 0
    else:
        pivot_index = _partitioniere(a, left, right)
        return pivot_index[1] + quick_sort(a, left, pivot_index[0] - 1) + quick_sort(a, pivot_index[0] + 1, right)


def _partitioniere(a: List[int], left: int, right: int) -> Tuple[int, int]:
    pivot = a[right]
    i = left - 1
    s = 0
    for j in range(left, right):
        if a[j] >= pivot:
            i += 1
            swap(a, j, i)
            s += 1
    swap(a, i + 1, right)
    s += 1
    return (i + 1, s)


def swap(a: List[int], low: int, height: int) -> None:
    print(f"element at index :   {low}\that den Wert:   {a[low]}     into Index    :{height}   Wert: {a[height]}")
    a[low], a[height] = a[height], a[low]


if __name__ == "__main__":
    main()
