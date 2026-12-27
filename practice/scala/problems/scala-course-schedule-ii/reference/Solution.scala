class Solution {
  def findOrder(numCourses: Int, prerequisites: Array[Array[Int]]): Array[Int] = {
    val incoming: Array[Int] = Array.ofDim[Int](numCourses)
    val outgoing: Array[Int] = Array.ofDim[Int](numCourses)
    for (pair <- prerequisites) {
      incoming(pair(0)) += 1
      outgoing(pair(1)) += 1
    }
    val dependents: Array[Array[Int]] = Array.ofDim[Int](numCourses, 0)
    locally {
      var course = 0
      while (course < numCourses) {
        dependents(course) = Array.ofDim[Int](outgoing(course))
        outgoing(course) = 0
        course += 1
      }
    }
    for (pair <- prerequisites) {
      dependents(pair(1))(outgoing(pair(1))) = pair(0)
      outgoing(pair(1)) += 1
    }
    val order: Array[Int] = Array.ofDim[Int](numCourses)
    var next: Int = 0
    locally {
      var course = 0
      while (course < numCourses) {
        if (incoming(course) == 0) {
          order(next) = course
          next += 1
        }
        course += 1
      }
    }
    var read: Int = 0
    while (read < next) {
      val course: Int = order(read)
      read += 1
      for (dependent <- dependents(course)) {
        incoming(dependent) -= 1
        if (incoming(dependent) == 0) {
          order(next) = dependent
          next += 1
        }
      }
    }
    if (next != numCourses) {
      return Array.empty[Int]
    }
    return order
  }
}
