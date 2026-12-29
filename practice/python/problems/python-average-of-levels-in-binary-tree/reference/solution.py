from models import TreeNode


class Solution:
    def average_of_levels(self, root: TreeNode | None) -> list[float]:
        result = []
        queue = []
        if root != None:
            queue.append(root)
        read = 0
        while read < len(queue):
            end = len(queue)
            width = end - read
            sumValue = 0.0
            while read < end:
                nodeValue = queue[read]
                read += 1
                if nodeValue != None:
                    sumValue += float(nodeValue.val)
                    if nodeValue.left != None:
                        queue.append(nodeValue.left)
                    if nodeValue.right != None:
                        queue.append(nodeValue.right)
            result.append(sumValue / float(width))
        return result
