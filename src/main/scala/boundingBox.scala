package edu.luc.cs.laufer.cs371.shapes

// TODO: implement this behavior

import com.typesafe.scalalogging.Logger
import Shape.*

object boundingBox:
  private val logger = Logger(getClass)

  def apply(s: Shape): Location =
    logger.debug(s"Computing bounding box for shape: $s")

    val result: Location = s match
      case Rectangle(w, h) =>
        logger.debug(s"Rectangle($w, $h) → Location(0,0,Rectangle($w,$h))")
        Location(0, 0, Rectangle(w, h))

      case Ellipse(rx, ry) =>
        logger.debug(s"Ellipse($rx, $ry) → Location(-$rx,-$ry,Rectangle(${rx*2},${ry*2}))")
        Location(-rx, -ry, Rectangle(rx * 2, ry * 2))

      case Location(x, y, inner) =>
        val Shape.Location(ix, iy, Rectangle(iw, ih)) = apply(inner): @unchecked
        val loc: Location = Shape.Location(x + ix, y + iy, Rectangle(iw, ih))
        logger.debug(s"Location($x, $y, $inner) → $loc")
        loc

      case Group(children @ _*) if children.isEmpty =>
        logger.debug("Empty group → Location(0,0,Rectangle(0,0))")
        Location(0, 0, Rectangle(0, 0))

      case Group(children @ _*) =>
        logger.debug(s"Group with ${children.size} children")
        val boxes = children.map(apply)
        val quads = boxes.collect { case Shape.Location(x, y, Rectangle(w, h)) => (x, y, w, h) }
        val (minX, minY, maxX, maxY) =
          quads.foldLeft((Int.MaxValue, Int.MaxValue, Int.MinValue, Int.MinValue)) {
            case ((minx, miny, maxx2, maxy2), (x, y, w, h)) =>
              (Math.min(minx, x), Math.min(miny, y), Math.max(maxx2, x + w), Math.max(maxy2, y + h))
          }
        val loc: Location = Shape.Location(minX, minY, Rectangle(maxX - minX, maxY - minY))
        logger.debug(s"Group bounding box → $loc")
        loc

    logger.debug(s"Final bounding box for $s → $result")
    result