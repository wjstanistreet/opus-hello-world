scalaVersion := "3.8.4"

lazy val root = rootProject
  .settings(
    name := "opus-hello-world",
    version := "0.1.0",
    scalacOptions ++= Seq(
      "-deprecation",
      "-feature",
      "-unchecked",
      "-explain"
    ),
    libraryDependencies ++= Seq(
      "org.scalameta" %% "munit" % "1.2.3" % Test
    )
  )
