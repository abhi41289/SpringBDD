package springbootcucumber;

import io.cucumber.spring.CucumberContextConfiguration;
import org.oe.oemicroservices.OemicroservicesApplication;
import org.springframework.boot.test.context.SpringBootTest;

/**
 * Boots the Spring application once on a random port and shares the
 * context with every Cucumber step definition class.
 */
@CucumberContextConfiguration
@SpringBootTest(classes = OemicroservicesApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class CucumberSpringConfiguration {
}
