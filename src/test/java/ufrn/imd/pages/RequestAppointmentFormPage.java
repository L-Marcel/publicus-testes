package ufrn.imd.pages;

import java.time.Duration;
import java.time.LocalDate;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ufrn.imd.abstracts.GenericPage;

public abstract class RequestAppointmentFormPage<T extends RequestAppointmentFormPage<T>> extends GenericPage<T> {
  protected RequestAppointmentFormPage(WebDriver driver) {
    super(driver);
  }

  public T date(LocalDate date) {
    this.selectDate("Data prevista", date);
    logger.info("Data prevista definida: " + date);
    return this.self();
  }

  public T time(String expectedTime) {
    this.selectMenuOption("Hora prevista", expectedTime);
    logger.info("Hora prevista selecionada: " + expectedTime);
    return this.self();
  }

  public T institution(String institutionName) {
    this.selectMenuOption("Instituição", institutionName);
    logger.info("Instituição selecionada: " + institutionName);
    return this.self();
  }

  public T responsible(String responsibleName) {
    logger.info("Selecionando responsável: " + responsibleName);

    WebElement responsibleField = this.textareaByLabel("Responsável");

    if (!this.hasVisibleButtonContaining(responsibleName)) {
      new Actions(driver).sendKeys(Keys.TAB).perform();
      if (!this.waitBriefly(Duration.ofMillis(1500), d -> this.hasVisibleButtonContaining(responsibleName))) {
        new Actions(driver).moveToElement(responsibleField).click().perform();
        if (!this.waitBriefly(Duration.ofMillis(1500), d -> this.hasVisibleButtonContaining(responsibleName)))
          this.replaceText(responsibleField, responsibleName);
      }
    }

    By optionLocator = By.xpath(
      "//*[@role='button' and (contains(normalize-space(), '" + responsibleName + "') or contains(normalize-space(@aria-label), '" + responsibleName + "'))]"
    );

    this.until(
      "responsável \"" + responsibleName + "\" não encontrado na lista",
      ExpectedConditions.elementToBeClickable(optionLocator)
    ).click();

    this.until(
      "instituição do responsável não foi carregada",
      ExpectedConditions.presenceOfElementLocated(
        By.xpath(
          "//*[@role='button' and (normalize-space()='Editar instituição do responsável' or normalize-space(@aria-label)='Editar instituição do responsável')" +
            " and not(ancestor-or-self::*[@disabled or @aria-disabled='true'])]"
        )
      )
    );

    logger.info("Responsável selecionado: " + responsibleName);
    return this.self();
  }

  public T educationLevels(String... levels) {
    this.selectModalOptions("Níveis de ensino", levels);
    logger.info("Selecionados níveis de ensino: " + String.join(", ", levels));
    return this.self();
  }

  public T schoolYears(String... years) {
    this.selectModalOptions("Anos de ensino", years);
    logger.info("Selecionados anos de ensino: " + String.join(", ", years));
    return this.self();
  }

  public T ageGroups(String... groups) {
    this.selectModalOptions("Faixas etárias", groups);
    logger.info("Selecionadas faixas etárias: " + String.join(", ", groups));
    return this.self();
  }

  public T childrenOrTeens(int count) {
    this.replaceText(
      this.inputByLabel("N.° de crianças/adolescentes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de crianças/adolescentes: " + count);
    return this.self();
  }

  public T adults(int count) {
    this.replaceText(
      this.inputByLabel("N.° de adultos"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de adultos: " + count);
    return this.self();
  }

  public T educators(int count) {
    this.replaceText(
      this.inputByLabel("N.° de educadores/acompanhantes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de educadores/acompanhantes: " + count);
    return this.self();
  }

  public T specialNeedsVisitors(int count) {
    this.replaceText(
      this.inputByLabel("N.° de visitantes com NE"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de visitantes com NE: " + count);
    return this.self();
  }

  public T specialNeedsTypes(String types) {
    this.replaceText(
      this.textareaByLabel("Tipos de necessidades específicas"),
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

  public T visitObjective(String objective) {
    this.replaceText(
      this.textareaByLabel("Objetivo da visita"),
      objective
    );
    logger.info("Preenchido objetivo da visita");
    return this.self();
  }

  public T interestTopics(String topics) {
    this.replaceText(
      this.textareaByLabel("Temas de interesse na visita"),
      topics
    );
    logger.info("Preenchidos temas de interesse na visita");
    return this.self();
  }

  public T desiredSpaces(String spaces) {
    this.replaceText(
      this.textareaByLabel("Espaços de visitação desejados"),
      spaces
    );
    logger.info("Preenchidos espaços de visitação desejados");
    return this.self();
  }

  public T desiredServices(String services) {
    this.replaceText(
      this.textareaByLabel("Atendimentos desejados"),
      services
    );
    logger.info("Preenchidos atendimentos desejados");
    return this.self();
  }

  public T preparatoryActivities(String activities) {
    this.replaceText(
      this.textareaByLabel("Atividades preparatórias para a visita"),
      activities
    );
    logger.info("Preenchidas atividades preparatórias para a visita");
    return this.self();
  }

  public T postVisitActivities(String activities) {
    this.replaceText(
      this.textareaByLabel("Atividades posteriores à visita"),
      activities
    );
    logger.info("Preenchidas atividades posteriores à visita");
    return this.self();
  }

  public T notes(String notes) {
    this.replaceText(
      this.textareaByLabel("Observações"),
      notes
    );
    logger.info("Preenchidas observações do agendamento");
    return this.self();
  }
}
