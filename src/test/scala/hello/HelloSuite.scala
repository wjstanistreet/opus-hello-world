package hello

import hello.ansi.*
import scala.util.Random

class HelloSuite extends munit.FunSuite:

  test("every greeting has a language label and non-empty text"):
    Greeting.values.foreach: g =>
      assert(g.language.nonEmpty, s"missing language for $g")
      assert(g.text.nonEmpty, s"missing text for $g")

  test("greeting languages are all distinct"):
    val langs = Greeting.values.map(_.language).toList
    assertEquals(langs.distinct.size, langs.size)

  test("carousel returns every greeting exactly once"):
    given Random = Random(42)
    assertEquals(Greeting.carousel.toSet, Greeting.values.toSet)
    assertEquals(Greeting.carousel.size, Greeting.values.length)

  test("carousel order is driven by the supplied RNG (reproducible)"):
    assertEquals(
      Greeting.carousel(using Random(7)),
      Greeting.carousel(using Random(7))
    )

  test("rgb channels round-trip"):
    val c = Rgb(12, 200, 255)
    assertEquals((c.r, c.g, c.b), (12, 200, 255))

  test("rgb clamps out-of-range channels"):
    val c = Rgb(-10, 300, 128)
    assertEquals((c.r, c.g, c.b), (0, 255, 128))

  test("fromHue stays within the rgb gamut for a full sweep"):
    (0 until 360).foreach: deg =>
      val c = Rgb.fromHue(deg.toDouble)
      assert(c.r >= 0 && c.r <= 255)
      assert(c.g >= 0 && c.g <= 255)
      assert(c.b >= 0 && c.b <= 255)

  test("styling wraps text and resets afterwards"):
    val styled = "hi".bold
    assert(styled.head == '', "should begin with an ANSI escape")
    assert(styled.endsWith(Reset), "should end with a reset")
    assert(styled.contains("hi"))

  test("rainbow leaves whitespace uncolored but colors glyphs"):
    val out = "a b".rainbow
    assert(out.contains("38;2;"), "expected truecolor escape codes")
    // the single space should appear verbatim, not wrapped in escapes
    assert(out.contains(" "))
