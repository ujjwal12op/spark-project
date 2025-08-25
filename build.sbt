ThisBuild / version := "0.1.0-SNAPSHOT"

ThisBuild / scalaVersion := "3.3.6"

lazy val root = (project in file("."))
  .settings(
    name := "SparkStreaming230825",
    idePackagePrefix := Some("com.Stream.Demo")
  )
scalaVersion := "2.13.16"

libraryDependencies ++= Seq(
  "org.apache.spark" %% "spark-core" % "4.0.0",
  "org.apache.spark" %% "spark-sql"  % "4.0.0",
  "org.apache.spark" %% "spark-mllib" % "4.0.0"
)
libraryDependencies += "org.apache.logging.log4j" % "log4j-slf4j-impl" % "2.22.0"

libraryDependencies ++= Seq(
  "org.apache.logging.log4j" % "log4j-api" % "2.22.0",
  "org.apache.logging.log4j" % "log4j-core" % "2.22.0",

)

