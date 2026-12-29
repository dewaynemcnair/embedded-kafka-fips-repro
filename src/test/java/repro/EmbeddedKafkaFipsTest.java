package repro;

import java.security.Security;

import org.junit.jupiter.api.Test;
import org.springframework.kafka.test.EmbeddedKafkaKraftBroker;

class EmbeddedKafkaFipsTest {

  static {
    // Same as an application that runs with bc-fips; skipped when the jar is not on the classpath.
    try {
      Security.insertProviderAt(
          (java.security.Provider) Class.forName("org.bouncycastle.jcajce.provider.BouncyCastleFipsProvider")
              .getDeclaredConstructor().newInstance(), 1);
    } catch (ClassNotFoundException ignored) {
      // baseline variant
    } catch (ReflectiveOperationException e) {
      throw new IllegalStateException(e);
    }
  }

  @Test
  void embeddedBrokerStarts() {
    EmbeddedKafkaKraftBroker broker = new EmbeddedKafkaKraftBroker(1, 1, "repro-topic");
    try {
      broker.afterPropertiesSet();
    } finally {
      broker.destroy();
    }
  }
}
