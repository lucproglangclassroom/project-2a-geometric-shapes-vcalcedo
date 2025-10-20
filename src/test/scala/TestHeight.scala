package edu.luc.cs.laufer.cs371.shapes

import org.scalatest.funsuite.AnyFunSuite
import TestFixtures.*

class TestHeight extends AnyFunSuite:
  test("simple rectangle height") { assert(height(simpleRectangle) == 1) }
  test("simple location height") { assert(height(simpleLocation) == 2) }
  test("complex group height") { assert(height(complexGroup) >= 3) }
end TestHeight
