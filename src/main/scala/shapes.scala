package edu.luc.cs.laufer.cs371.shapes

/** data Shape = Rectangle(w, h) | Location(x, y, Shape) | Ellipse(rx, ry) | Group(Shape*) */
enum Shape derives CanEqual:
  case Rectangle(width: Int, height: Int)
  case Ellipse(rx: Int, ry: Int)
  case Location(x: Int, y: Int, shape: Shape)
  case Group(shapes: Shape*)

  // Use a constructor for validation
  def validate(): Unit = this match
    case Rectangle(w, h) =>
      require(w >= 0, "Width must be non-negative")
      require(h >= 0, "Height must be non-negative")
    case Ellipse(rx, ry) =>
      require(rx >= 0, "Ellipse radius X must be non-negative")
      require(ry >= 0, "Ellipse radius Y must be non-negative")
    case _ => ()

end Shape