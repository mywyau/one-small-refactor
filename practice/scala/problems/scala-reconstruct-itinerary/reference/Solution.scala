import scala.collection.mutable
import scala.jdk.CollectionConverters.*

class Solution {
  def findItinerary(tickets: java.util.List[java.util.List[String]]): java.util.List[String] = {
    val destinations = mutable.Map.empty[String, mutable.PriorityQueue[String]]
    for (ticket <- tickets.asScala) {
      val outgoing = destinations.getOrElseUpdate(ticket.get(0), mutable.PriorityQueue.empty[String](Ordering.String.reverse))
      outgoing.enqueue(ticket.get(1))
    }

    val reversed = mutable.ArrayBuffer.empty[String]
    val path = mutable.ArrayBuffer("JFK")
    while (path.nonEmpty) {
      destinations.get(path.last) match {
        case Some(outgoing) if outgoing.nonEmpty => path += outgoing.dequeue()
        case _ => reversed += path.remove(path.size - 1)
      }
    }
    reversed.reverse.asJava
  }
}
