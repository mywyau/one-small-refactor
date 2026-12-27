class Codec {
  def serialize(root: TreeNode): String = {
    val encoded = new StringBuilder

    def write(node: TreeNode): Unit = {
      if (encoded.nonEmpty) {
        encoded.append(',')
      }
      if (node == null) {
        encoded.append('#')
      } else {
        encoded.append(node.`val`)
        write(node.left)
        write(node.right)
      }
    }

    write(root)
    encoded.toString
  }

  def deserialize(data: String): TreeNode = {
    val tokens = data.split(",").iterator
    def read(): TreeNode = {
      val token = tokens.next()
      if (token == "#") {
        null
      } else {
        val node = new TreeNode(token.toInt)
        node.left = read()
        node.right = read()
        node
      }
    }
    read()
  }
}
