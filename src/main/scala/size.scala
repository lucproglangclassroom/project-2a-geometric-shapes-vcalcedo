package edu.luc.cs.laufer.cs371.shapes

import Shape.*

object size:
  def apply(s: Shape): Int = s match
    case Rectangle(_, _) | Ellipse(_, _) => 1
    case Location(_, _, inner) => apply(inner)
    case Group(children @ _*) => children.map(apply).sum
