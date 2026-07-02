package hello

/** A big ASCII-art banner, rendered as a sequence of lines.
  *
  * The art is the classic figlet "Standard" font spelling out
  * `Hello World`. Kept as a raw triple-quoted string so the many
  * backslashes need no escaping.
  */
object Banner:

  private val art: String =
    """ _   _      _ _         __        __         _     _
| | | | ___| | | ___    \ \      / /__  _ __| | __| |
| |_| |/ _ \ | |/ _ \    \ \ /\ / / _ \| '__| |/ _` |
|  _  |  __/ | | (_) |    \ V  V / (_) | |  | | (_| |
|_| |_|\___|_|_|\___/      \_/\_/ \___/|_|  |_|\__,_|"""

  /** The banner split into individual lines, ready to colorize and print. */
  def render: Vector[String] =
    art.linesIterator.toVector
