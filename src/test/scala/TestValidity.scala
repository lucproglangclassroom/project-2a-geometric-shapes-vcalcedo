package edu.luc.cs.laufer.cs371.shapes

import org.scalatest.funsuite.AnyFunSuite
import Shape.*

class TestValidity extends AnyFunSuite:

  test("Rectangle should reject negative dimensions") {
    assertThrows[IllegalArgumentException] { Rectangle(-5, 10) }
  }

  test("Ellipse should reject negative radii") {
    assertThrows[IllegalArgumentException] { Ellipse(20, -5) }
  }

  test("Valid shapes should construct normally") {
    Rectangle(10, 10)
    Ellipse(5, 5)
  }
end TestValidity