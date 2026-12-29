# Embedded Kafka 4.4 broker vs. bc-fips

`spring-kafka-test` 4.2.1 (Kafka 4.4.0) starts `KafkaClusterTestKit`, which always builds SSL configs through
`TestSslUtils`. That needs non-FIPS BouncyCastle (`bcpkix-jdk18on`) at runtime and conflicts with `bc-fips`.

Run one variant at a time:

    ./gradlew test -Pvariant=no-fips                      # no bc-fips: passes
    ./gradlew test -Pvariant=nonfips-excluded             # bc-fips, non-FIPS jars excluded: fails NoClassDefFoundError BouncyCastleProvider
    ./gradlew test -Pvariant=fips-and-nonfips             # bc-fips + non-FIPS jars: fails NoSuchMethodError CryptoServicesRegistrar.checkConstraints
    ./gradlew test -Pvariant=fips-and-nonfips-fips-first  # bc-fips first on the classpath + non-FIPS jars: fails NoSuchMethodError CryptoServicesRegistrar.checkConstraints
