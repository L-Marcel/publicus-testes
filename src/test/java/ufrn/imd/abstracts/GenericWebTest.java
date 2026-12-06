package ufrn.imd.abstracts;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.util.Set;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import ufrn.imd.utils.Driver;

public abstract class GenericWebTest {
  protected WebDriver driver;

  @BeforeEach
  void beforeEach() {
    driver = new Driver();
  }

  @AfterEach
  void afterEach() {
    driver.quit();
  }

  protected LocalDate nextDateExcluding(DayOfWeek... excludedDays) {
    Set<DayOfWeek> excluded = Set.of(excludedDays);
    LocalDate date = LocalDate.now().plusDays(1);
    while (excluded.contains(date.getDayOfWeek()))
      date = date.plusDays(1);
    return date;
  }
}
