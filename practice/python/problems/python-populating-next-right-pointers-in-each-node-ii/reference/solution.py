from models import NextTreeNode


class Solution:
    def connect(self, root: NextTreeNode | None) -> NextTreeNode | None:
        level = root
        if level != None:
            level.next = None
        while level != None:
            dummy = NextTreeNode(0)
            tail = dummy
            current = level
            while current != None:
                if current.left != None:
                    tail.next = current.left
                    tail = current.left
                if current.right != None:
                    tail.next = current.right
                    tail = current.right
                current = current.next
            tail.next = None
            level = dummy.next
        return root
