class Solution {
  def countRoutes(tasks: Int, links: Array[Array[Int]], start: Int, finish: Int): Int = {
    val incoming: Array[Int] = Array.ofDim[Int](tasks)
    val degree: Array[Int] = Array.ofDim[Int](tasks)
    for (link <- links) {
      degree(link(0)) += 1
      incoming(link(1)) += 1
    }
    val nextTasks: Array[Array[Int]] = Array.ofDim[Int](tasks, 0)
    locally {
      var task = 0
      while (task < tasks) {
        nextTasks(task) = Array.ofDim[Int](degree(task))
        degree(task) = 0
        task += 1
      }
    }
    for (link <- links) {
      val origin: Int = link(0)
      nextTasks(origin)(degree(origin)) = link(1)
      degree(origin) += 1
    }
    val paths: Array[Int] = Array.ofDim[Int](tasks)
    paths(start) = 1
    val queue: Array[Int] = Array.ofDim[Int](tasks)
    var next: Int = 0
    locally {
      var task = 0
      while (task < tasks) {
        if (incoming(task) == 0) {
          queue(next) = task
          next += 1
        }
        task += 1
      }
    }
    var read: Int = 0
    while (read < next) {
      val task: Int = queue(read)
      read += 1
      for (neighbor <- nextTasks(task)) {
        paths(neighbor) = (paths(neighbor) + paths(task)) % 1000000007
        incoming(neighbor) -= 1
        if (incoming(neighbor) == 0) {
          queue(next) = neighbor
          next += 1
        }
      }
    }
    return paths(finish)
  }
}
