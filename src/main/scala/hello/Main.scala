package hello

import hello.ansi.*

/** An impressive, zero-dependency "Hello, World" for Scala 3.
  *
  *   - a 24-bit rainbow ASCII banner
  *   - a typewriter-style reveal
  *   - greetings carried in from around the world
  *
  * Run it with `sbt run`.
  */
@main def helloWorld(): Unit =
  banner()
  println()
  typewriter("Hello, World — from Scala 3 running on the JVM.", _.bold)
  println()
  worldTour()
  println()
  println("  Made with Scala 3 ✦ opaque types, enums, extensions & truecolor.".italic)

/** Print the ASCII banner with a per-row rainbow gradient. */
private def banner(): Unit =
  Banner.render.foreach(line => println(line.rainbow))

/** Reveal `text` one glyph at a time, optionally styling each frame. */
private def typewriter(text: String, style: String => String = identity, delayMs: Long = 14): Unit =
  text.foreach: ch =>
    print(style(ch.toString))
    Console.out.flush()
    if delayMs > 0 then Thread.sleep(delayMs)
  println()

/** List every greeting, language label tinted along the spectrum. */
private def worldTour(): Unit =
  val greetings = Greeting.carousel
  val labelWidth = greetings.map(_.language.length).max
  println("  The whole world says hello:".italic)
  greetings.zipWithIndex.foreach: (g, i) =>
    val hue   = i.toDouble / greetings.size * 320.0
    val pad   = " " * (labelWidth - g.language.length)
    val label = (g.language + pad).fg(Rgb.fromHue(hue))
    println(s"    $label  ${g.text}")
