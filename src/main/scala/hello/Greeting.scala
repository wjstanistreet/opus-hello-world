package hello

import scala.util.Random

/** A "hello, world" in one of the languages of the world.
  *
  * Modelled as a Scala 3 `enum` with parameters — each case carries both its
  * language label and the greeting text.
  */
enum Greeting(val language: String, val text: String):
  case English   extends Greeting("English",   "Hello, World!")
  case Spanish   extends Greeting("Español",    "¡Hola, Mundo!")
  case French    extends Greeting("Français",   "Bonjour, le Monde!")
  case German    extends Greeting("Deutsch",    "Hallo, Welt!")
  case Italian   extends Greeting("Italiano",   "Ciao, Mondo!")
  case Portugues extends Greeting("Português",  "Olá, Mundo!")
  case Japanese  extends Greeting("日本語",       "こんにちは、世界！")
  case Korean    extends Greeting("한국어",       "안녕하세요, 세계!")
  case Chinese   extends Greeting("中文",         "你好，世界！")
  case Hindi     extends Greeting("हिन्दी",       "नमस्ते, दुनिया!")
  case Arabic    extends Greeting("العربية",     "مرحبا بالعالم!")
  case Russian   extends Greeting("Русский",     "Привет, мир!")
  case Greek     extends Greeting("Ελληνικά",    "Γειά σου, Κόσμε!")
  case Swahili   extends Greeting("Kiswahili",   "Salamu, Dunia!")
  case Esperanto extends Greeting("Esperanto",   "Saluton, Mondo!")

object Greeting:

  /** Every greeting, in a fresh random order — so each run feels alive. */
  def carousel(using rng: Random = Random): List[Greeting] =
    rng.shuffle(values.toList)
