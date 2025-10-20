package edu.luc.cs.laufer.cs371.shapes

import org.scalatest.funsuite.AnyFunSuite
import TestFixtures.*

class TestSize extends AnyFunSuite:
  test("simple rectangle size") { assert(size(simpleRectangle) == 1) }
  test("simple group size") { assert(size(simpleGroup) == 2) }
  test("complex group size") { assert(size(complexGroup) > 3) }
end TestSize
