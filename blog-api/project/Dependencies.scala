import sbt.*

object Dependencies {

  object Versions {
    val tofu = "0.14.3"
    val specs2 = "4.23.0"
    val http4s = "0.23.39"
    val logback = "1.6.10"
    val circe = "0.14.17"
    val typesafeConfig = "1.4.10"
    val pureconfig = "0.17.11"
    val doobie = "1.0.0-RC14"
    val log4cats = "2.8.0"
    val mouse = "1.4.0"
    val chimney = "2.1.1"
    val fly4s = "2.0.0"
    val flyway = "13.13.0"
    val scalacheckShapeless = "1.3.2"
    val testcontainersScala = "0.44.1"
    val testcontainersPostgresql = "2.0.5"
    val catsEffectTesting = "1.8.0"
    val tapir = "1.14.1"
    val caffeine = "3.3.1"
    val otel4sSdk = "0.19.5"
    val http4sOtel4s = "0.20.0"
    val logstashLogbackEncoder = "9.0"
    val distage = "1.2.25"
  }

  val http4sEmberServer = "org.http4s" %% "http4s-ember-server" % Versions.http4s
  val http4sCirce = "org.http4s" %% "http4s-circe" % Versions.http4s
  val http4sDsl = "org.http4s" %% "http4s-dsl" % Versions.http4s
  val circeParser = "io.circe" %% "circe-parser" % Versions.circe
  val circeGeneric = "io.circe" %% "circe-generic" % Versions.circe
  val doobieCore = "org.typelevel" %% "doobie-core" % Versions.doobie
  val doobiePostgres = "org.typelevel" %% "doobie-postgres" % Versions.doobie
  val doobieHikari = "org.typelevel" %% "doobie-hikari" % Versions.doobie
  val tofuDerivation = "tf.tofu" %% "tofu-derivation" % Versions.tofu
  val tofuDoobie = "tf.tofu" %% "tofu-doobie-ce3" % Versions.tofu
  val logbackClassic = "ch.qos.logback" % "logback-classic" % Versions.logback
  val typesafeConfig = "com.typesafe" % "config" % Versions.typesafeConfig
  val pureconfig = "com.github.pureconfig" %% "pureconfig" % Versions.pureconfig
  val log4cats = "org.typelevel" %% "log4cats-core" % Versions.log4cats
  val log4catsSlf4j = "org.typelevel" %% "log4cats-slf4j" % Versions.log4cats
  val mouse = "org.typelevel" %% "mouse" % Versions.mouse
  val chimney = "io.scalaland" %% "chimney" % Versions.chimney
  val fly4s = "com.github.geirolz" %% "fly4s" % Versions.fly4s
  val flywayPostgresql = "org.flywaydb" % "flyway-database-postgresql" % Versions.flyway
  val scalacheckShapeless =
    "com.github.alexarchambault" %% "scalacheck-shapeless_1.18" % Versions.scalacheckShapeless
  val testcontainersScala = "com.dimafeng" %% "testcontainers-scala" % Versions.testcontainersScala
  val testcontainersPostgresql =
    "org.testcontainers" % "testcontainers-postgresql" % Versions.testcontainersPostgresql
  val specs2 = "org.specs2" %% "specs2-core" % Versions.specs2
  val catsEffectTestingSpecs2 =
    "org.typelevel" %% "cats-effect-testing-specs2" % Versions.catsEffectTesting
  val caffeine = "com.github.ben-manes.caffeine" % "caffeine" % Versions.caffeine
  val otel4sSdkMetrics = "org.typelevel" %% "otel4s-sdk-metrics" % Versions.otel4sSdk
  val otel4sSdkExporterPrometheus =
    "org.typelevel" %% "otel4s-sdk-exporter-prometheus" % Versions.otel4sSdk
  val http4sOtel4sMetrics =
    "org.http4s" %% "http4s-otel4s-middleware-metrics" % Versions.http4sOtel4s
  val logstashLogbackEncoder =
    "net.logstash.logback" % "logstash-logback-encoder" % Versions.logstashLogbackEncoder
  val tapirJsonCirce = "com.softwaremill.sttp.tapir" %% "tapir-json-circe" % Versions.tapir
  val tapirHttp4sServer = "com.softwaremill.sttp.tapir" %% "tapir-http4s-server" % Versions.tapir
  val tapirSwaggerUiBundle =
    "com.softwaremill.sttp.tapir" %% "tapir-swagger-ui-bundle" % Versions.tapir
  val distageCore = "io.7mind.izumi" %% "distage-core" % Versions.distage
  val distageFramework = "io.7mind.izumi" %% "distage-framework" % Versions.distage
}
