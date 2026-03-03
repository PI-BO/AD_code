from typing import List


def main() -> None:
    print(f"5//2 = {5 // 2}")
    test = [1, 4, 6, 7, 9, 11, 12]
    ret = binary_search_rec(test, 0, 0, len(test) - 1)
    print(f"an oder nach Index: {ret}")
    ret = binary_search_iterative(test, 0, 0, len(test) - 1)
    print(f"an oder nach Index: {ret}")


def binary_search_rec(A: List[int], searchvalue: int, bottom: int, top: int) -> int:
    """Recursive binary search on ascending sorted array.
    Invariants: searchvalue >= A[i] for all i < bottom,
                searchvalue < A[i] for all i > top
    """
    if top == bottom:
        return top
    mid = bottom + (top - bottom) // 2
    if A[mid] == searchvalue:
        return mid
    elif A[mid] > searchvalue:
        return binary_search_rec(A, searchvalue, bottom, mid - 1)
    else:
        return binary_search_rec(A, searchvalue, mid + 1, top)


def binary_search_rec_reverse(A: List[int], searchvalue: int, bottom: int, top: int) -> int:
    """Recursive binary search on descending sorted array."""
    if top == bottom:
        return top
    mid = bottom + (top - bottom) // 2
    if A[mid] == searchvalue:
        return mid
    elif A[mid] < searchvalue:  # ">" for ascending instead of descending
        return binary_search_rec_reverse(A, searchvalue, bottom, mid - 1)
    else:
        return binary_search_rec_reverse(A, searchvalue, mid + 1, top)


def binary_search_iterative(A: List[int], searchvalue: int, bottom: int, top: int) -> int:
    """Iterative binary search on ascending sorted array."""
    top = len(A) - 1
    while bottom < top:
        mid = bottom + (top - bottom) // 2
        if A[mid] == searchvalue:
            return mid
        elif A[mid] > searchvalue:
            top = mid - 1
        else:
            bottom = mid + 1
    return top


if __name__ == "__main__":
    main()
