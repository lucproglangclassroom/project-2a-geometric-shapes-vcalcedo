package edu.luc.cs.laufer.cs371.shapes

import Shape.*

object scale:
  def apply(factor: Double, s: Shape): Shape = s match
    case Rectangle(w, h) =>
      Rectangle((w * factor).toInt, (h * factor).toInt)
    case Ellipse(rx, ry) =>
      Ellipse((rx * factor).toInt, (ry * factor).toInt)
    case Location(x, y, inner) =>
      Location((x * factor).toInt, (y * factor).toInt, apply(factor, inner))
    case Group(children @ _*) =>
      Group(children.map(apply(factor, _))*)
