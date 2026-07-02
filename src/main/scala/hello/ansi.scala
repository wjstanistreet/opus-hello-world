package hello

/** Minimal, dependency-free ANSI styling for the terminal.
  *
  * A small showcase of Scala 3 features:
  *   - `opaque type Rgb` — a zero-cost wrapper over a packed `Int`
  *   - extension methods that read like methods on `String`
  *   - 24-bit "truecolor" escape sequences for smooth gradients
  */
object ansi:

  private val Esc: String   = "["
  val Reset: String         = s"${Esc}0m"

  /** A packed 24-bit color: `0xRRGGBB`, stored without allocation. */
  opaque type Rgb = Int

  object Rgb:
    def apply(r: Int, g: Int, b: Int): Rgb =
      ((clamp(r) << 16) | (clamp(g) << 8) | clamp(b))

    /** A fully-saturated point on the color wheel.
      *
      * @param hue degrees, wrapped into `[0, 360)`
      */
    def fromHue(hue: Double): Rgb =
      val h       = (((hue % 360) + 360) % 360) / 60.0
      val x       = 1.0 - math.abs((h % 2.0) - 1.0)
      val (r, g, b) = h.toInt match
        case 0 => (1.0, x, 0.0)
        case 1 => (x, 1.0, 0.0)
        case 2 => (0.0, 1.0, x)
        case 3 => (0.0, x, 1.0)
        case 4 => (x, 0.0, 1.0)
        case _ => (1.0, 0.0, x)
      apply((r * 255).round.toInt, (g * 255).round.toInt, (b * 255).round.toInt)

    private def clamp(c: Int): Int = math.max(0, math.min(255, c))

  extension (c: Rgb)
    def r: Int = (c >> 16) & 0xff
    def g: Int = (c >> 8) & 0xff
    def b: Int = c & 0xff

  extension (s: String)
    def fg(c: Rgb): String = s"${Esc}38;2;${c.r};${c.g};${c.b}m$s$Reset"
    def bold: String       = s"${Esc}1m$s$Reset"
    def italic: String     = s"${Esc}3m$s$Reset"

    /** Paint each glyph along a hue gradient — a terminal rainbow.
      * Whitespace is left untouched so backgrounds stay clean.
      */
    def rainbow: String =
      val spread = 320.0
      val n      = math.max(s.length - 1, 1)
      val sb     = StringBuilder()
      for (ch, i) <- s.zipWithIndex do
        if ch.isWhitespace then sb.append(ch)
        else sb.append(ch.toString.fg(Rgb.fromHue(i.toDouble / n * spread)))
      sb.toString
