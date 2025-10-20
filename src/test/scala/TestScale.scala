package edu.luc.cs.laufer.cs371.shapes

import org.scalatest.funsuite.AnyFunSuite
import TestFixtures.*
import Shape.*

class TestScale extends AnyFunSuite:
  test("rectangle scaling") {
    val scaled = scale(2.0, Rectangle(10, 20))
    assert(scaled == Rectangle(20, 40))
  }

  test("ellipse scaling") {
    val scaled = scale(0.5, Ellipse(10, 10))
    assert(scaled == Ellipse(5, 5))
  }

  test("location scaling") {
    val scaled = scale(2.0, Location(5, 5, Rectangle(10, 10)))
    assert(scaled == Location(10, 10, Rectangle(20, 20)))
  }
end TestScale
