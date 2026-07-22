# Moglix
To solve this problem, I used a stack to store indices instead of characters. I pushed -1 initially as the base index. Then I traversed the string, pushing the index of each '('. For each ')', I popped the stack. If it became empty, I pushed the current index as the new base; otherwise, I updated the maximum length using i - stack.peek()
