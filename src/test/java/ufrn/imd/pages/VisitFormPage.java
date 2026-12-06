package ufrn.imd.pages;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ufrn.imd.abstracts.GenericPage;

public abstract class VisitFormPage<T extends VisitFormPage<T>> extends GenericPage<T> {
  private static final Pattern TIME_PATTERN = Pattern.compile("\\b(\\d{2}:\\d{2})\\b");
  protected String visitTime;

  protected VisitFormPage(WebDriver driver) {
    super(driver);
  }

  public T singleVisit() {
    this.buttonByText("Visita avulsa").click();
    logger.info("Selecionada visita avulsa");
    return this.self();
  }

  public T groupVisit() {
    this.buttonByText("Visita em grupo").click();
    logger.info("Selecionada visita em grupo");
    return this.self();
  }

  public T visitors(int count) {
    this.replaceText(
      this.inputByLabel("N.º de visitantes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de visitantes: " + count);
    return this.self();
  }

  public T childrenOrTeens(int count) {
    this.replaceText(
      this.inputByLabel("N.º de crianças ou adolescentes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de crianças ou adolescentes: " + count);
    return this.self();
  }

  public T specialNeedsVisitors(int count) {
    this.replaceText(
      this.inputByLabel("N.º de visitantes com NE"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de visitantes com NE: " + count);
    return this.self();
  }

  public T specialNeedsTypes(String types) {
    this.replaceText(
      this.inputByLabel("Tipos de necessidades específicas"),
      types
    );
    logger.info("Preenchidos tipos de necessidades específicas");
    return this.self();
  }

  public T accessibilityResources(String resources) {
    this.replaceText(
      this.textareaByLabel("Recursos de acessibilidade necessários"),
      resources
    );
    logger.info("Preenchidos recursos de acessibilidade necessários");
    return this.self();
  }

  public T notes(String notes) {
    this.replaceText(
      this.textareaByLabel("Observações"),
      notes
    );
    logger.info("Preenchidas observações da visita");
    return this.self();
  }

  public T manualDateTime(String date, String time) {
    this.buttonByText("definição manual").click();
    this.replaceText(this.inputByLabel("Data da visita"), date);
    this.replaceText(this.inputByLabel("Horário da visita"), time);
    this.visitTime = time;
    logger.info("Preenchidos data e horário manuais: " + date + " " + time);
    return this.self();
  }

  protected String captureAutomaticTime() {
    WebElement dateTimeElement = this.until(
      "data e hora automática da visita não encontradas",
      ExpectedConditions.visibilityOfElementLocated(
        By.xpath("//flt-semantics-host//span[contains(normalize-space(), '/') and contains(normalize-space(), ':')]")
      )
    );

    Matcher matcher = TIME_PATTERN.matcher(dateTimeElement.getAttribute("textContent"));
    return matcher.find() ? matcher.group(1) : "";
  }

  public String visitTime() {
    return this.visitTime;
  }
}
