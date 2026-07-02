# Testing Claude CLI

This is a little entry project, testing Claude Opus 4.8, after getting to try the Claude CLI in a hackathon.

I gave Claude a blank Scala project called hello-world and asked it to create an "impressive hello world," seeing how it would interpret the word 'impressive'. This is what it came up with:

# opus-hello-world

A *Hello, World* that actually shows off the language. Zero dependencies at
runtime, built on **Scala 3.8** and **sbt 2.0**.

When you run it you get:

- a **24-bit truecolor rainbow** ASCII banner spelling out *Hello World*
- a **typewriter** reveal of the greeting
- a **world tour** — *hello* in 15 languages, each label tinted along the spectrum

```
sbt run
```

```
sbt test
```

## What it demonstrates

This is deliberately small but touches a cross-section of idiomatic Scala 3:

| Feature | Where |
| --- | --- |
| `opaque type` (zero-cost wrappers) | `Rgb` in [`ansi.scala`](src/main/scala/hello/ansi.scala) |
| Extension methods | `String.fg/.bold/.rainbow` in [`ansi.scala`](src/main/scala/hello/ansi.scala) |
| Parameterized `enum` | `Greeting` in [`Greeting.scala`](src/main/scala/hello/Greeting.scala) |
| Context parameters & defaults (`using`) | `Greeting.carousel` |
| `@main` entry point | [`Main.scala`](src/main/scala/hello/Main.scala) |
| Significant-indentation syntax | throughout |
| munit property-style tests | [`HelloSuite.scala`](src/test/scala/hello/HelloSuite.scala) |

## Layout

```
src/
  main/scala/hello/
    ansi.scala      — truecolor + styling, built on opaque types
    Banner.scala    — the figlet "Hello World" art
    Greeting.scala  — greetings around the world, as an enum
    Main.scala      — the @main that ties it together
  test/scala/hello/
    HelloSuite.scala
```

> Tip: a terminal with truecolor support (most modern ones) makes the gradient
> look its best.
