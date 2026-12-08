package tr.edu.sakarya.bil002.ui.runner;

import org.junit.platform.suite.api.IncludeEngines;
import org.junit.platform.suite.api.SelectClasspathResource;
import org.junit.platform.suite.api.Suite;

/**
 * Cucumber koşucusu: src/test/resources/features altındaki tüm .feature dosyalarını
 * JUnit 5 platformunda çalıştırır. Glue paketi ve rapor eklentileri
 * junit-platform.properties dosyasında tanımlıdır.
 */
@Suite
@IncludeEngines("cucumber")
@SelectClasspathResource("features")
public class CucumberTestRunner {
}
