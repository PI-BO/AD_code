"""Mirrors StackJavaMainRun.java - demonstrates Python's built-in list as a stack."""


def main() -> None:
    my_stack = []  # Python list as stack (equivalent to java.util.Stack)

    my_stack.append(1)
    my_stack.append(2)
    my_stack.append(3)
    my_stack.append(4)

    print(my_stack)
    my_stack.pop()
    print(my_stack)
    my_stack.pop()
    print(my_stack)
    my_stack.pop()
    print(my_stack)
    my_stack.pop()
    print(my_stack)


if __name__ == "__main__":
    main()
