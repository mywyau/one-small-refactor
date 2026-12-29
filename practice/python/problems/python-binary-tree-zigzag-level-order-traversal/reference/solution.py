from models import TreeNode


class Solution:
    def zigzag_level_order(self, root: TreeNode | None) -> list[list[int]]:
        result = []
        queue = []
        if root != None:
            queue.append(root)
        read = 0
        forward = True
        while read < len(queue):
            end = len(queue)
            width = end - read
            values = [0] * width
            for index in range(width):
                current = queue[read]
                read += 1
                if current != None:
                    if forward:
                        values[index] = current.val
                    else:
                        values[width - 1 - index] = current.val
                    if current.left != None:
                        queue.append(current.left)
                    if current.right != None:
                        queue.append(current.right)
            level = []
            for value in values:
                level.append(value)
            result.append(level)
            forward = not forward
        return result
