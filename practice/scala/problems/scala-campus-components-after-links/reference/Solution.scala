class Solution {
  def componentsAfterLinks(buildings: Int, links: Array[Array[Int]]): Array[Int] = {
    val parents: Array[Int] = Array.ofDim[Int](buildings)
    val sizes: Array[Int] = Array.ofDim[Int](buildings)
    locally {
      var building = 0
      while (building < buildings) {
        parents(building) = building
        sizes(building) = 1
        building += 1
      }
    }
    var groups: Int = buildings
    val history: Array[Int] = Array.ofDim[Int](links.length)
    locally {
      var index = 0
      while (index < links.length) {
        val left: Int = find(parents, links(index)(0))
        val right: Int = find(parents, links(index)(1))
        if (left != right) {
          groups -= 1
          if (sizes(left) < sizes(right)) {
            parents(left) = right
            sizes(right) += sizes(left)
          } else {
            parents(right) = left
            sizes(left) += sizes(right)
          }
        }
        history(index) = groups
        index += 1
      }
    }
    return history
  }

  private def find(parents: Array[Int], building: Int): Int = {
    var root: Int = building
    while (parents(root) != root) {
      parents(root) = parents(parents(root))
      root = parents(root)
    }
    return root
  }
}
