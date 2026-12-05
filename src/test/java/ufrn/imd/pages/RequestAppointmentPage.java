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

public class RequestAppointmentPage extends GenericPage<RequestAppointmentPage> {
  public RequestAppointmentPage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected RequestAppointmentPage self() {
    return this;
  }

  public RequestAppointmentPage date(LocalDate date) {
    this.selectDate("Data prevista", date);
    logger.info("Data prevista definida: " + date);
    return this;
  }

  public RequestAppointmentPage time(String expectedTime) {
    logger.info("Selecionando hora prevista: " + expectedTime);

    this.until(
      "campo \"Hora prevista\" não ficou habilitado",
      ExpectedConditions.elementToBeClickable(
        By.xpath(
          "//*[@role='button' and not(ancestor-or-self::*[@disabled or @aria-disabled='true'])" +
            " and (contains(normalize-space(), 'Hora prevista') or contains(normalize-space(@aria-label), 'Hora prevista'))]"
        )
      )
    ).click();

    this.clickableByRoleContaining("menuitem", expectedTime).click();
    this.waitUntilGone("menu de hora prevista não fechou", "[role='menu']");

    logger.info("Hora prevista selecionada: " + expectedTime);
    return this;
  }

  public RequestAppointmentPage responsible(String responsibleName) {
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
    return this;
  }

  public RequestAppointmentPage educationLevels(String... levels) {
    this.selectModalOptions("Níveis de ensino", levels);
    logger.info("Selecionados níveis de ensino: " + String.join(", ", levels));
    return this;
  }

  public RequestAppointmentPage schoolYears(String... years) {
    this.selectModalOptions("Anos de ensino", years);
    logger.info("Selecionados anos de ensino: " + String.join(", ", years));
    return this;
  }

  public RequestAppointmentPage ageGroups(String... groups) {
    this.selectModalOptions("Faixas etárias", groups);
    logger.info("Selecionadas faixas etárias: " + String.join(", ", groups));
    return this;
  }

  public RequestAppointmentPage childrenOrTeens(int count) {
    this.replaceText(
      this.inputByLabel("N.° de crianças/adolescentes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de crianças/adolescentes: " + count);
    return this;
  }

  public RequestAppointmentPage adults(int count) {
    this.replaceText(
      this.inputByLabel("N.° de adultos"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de adultos: " + count);
    return this;
  }

  public RequestAppointmentPage educators(int count) {
    this.replaceText(
      this.inputByLabel("N.° de educadores/acompanhantes"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de educadores/acompanhantes: " + count);
    return this;
  }

  public RequestAppointmentPage specialNeedsVisitors(int count) {
    this.replaceText(
      this.inputByLabel("N.° de visitantes com NE"),
      String.valueOf(count)
    );
    logger.info("Preenchido número de visitantes com NE: " + count);
    return this;
  }

  public RequestAppointmentPage specialNeedsTypes(String types) {
    this.replaceText(
      this.textareaByLabel("Tipos de necessidades específicas"),
      types
    );
    logger.info("Preenchidos tipos de necessidades específicas");
    return this;
  }

  public RequestAppointmentPage accessibilityResources(String resources) {
    this.replaceText(
      this.textareaByLabel("Recursos de acessibilidade necessários"),
      resources
    );
    logger.info("Preenchidos recursos de acessibilidade necessários");
    return this;
  }

  public RequestAppointmentPage visitObjective(String objective) {
    this.replaceText(
      this.textareaByLabel("Objetivo da visita"),
      objective
    );
    logger.info("Preenchido objetivo da visita");
    return this;
  }

  public RequestAppointmentPage interestTopics(String topics) {
    this.replaceText(
      this.textareaByLabel("Temas de interesse na visita"),
      topics
    );
    logger.info("Preenchidos temas de interesse na visita");
    return this;
  }

  public RequestAppointmentPage desiredSpaces(String spaces) {
    this.replaceText(
      this.textareaByLabel("Espaços de visitação desejados"),
      spaces
    );
    logger.info("Preenchidos espaços de visitação desejados");
    return this;
  }

  public RequestAppointmentPage desiredServices(String services) {
    this.replaceText(
      this.textareaByLabel("Atendimentos desejados"),
      services
    );
    logger.info("Preenchidos atendimentos desejados");
    return this;
  }

  public RequestAppointmentPage preparatoryActivities(String activities) {
    this.replaceText(
      this.textareaByLabel("Atividades preparatórias para a visita"),
      activities
    );
    logger.info("Preenchidas atividades preparatórias para a visita");
    return this;
  }

  public RequestAppointmentPage postVisitActivities(String activities) {
    this.replaceText(
      this.textareaByLabel("Atividades posteriores à visita"),
      activities
    );
    logger.info("Preenchidas atividades posteriores à visita");
    return this;
  }

  public RequestAppointmentPage notes(String notes) {
    this.replaceText(
      this.textareaByLabel("Observações"),
      notes
    );
    logger.info("Preenchidas observações do agendamento");
    return this;
  }

  public HomePage submit() {
    this.buttonByText("Solicitar agendamento").click();
    logger.info("Solicitação de agendamento enviada");
    this.buttonByText("Solicitar agendamento de visita");
    return new HomePage(driver);
  }

  public HomePage cancel() {
    this.buttonByText("Cancelar").click();
    logger.info("Solicitação de agendamento cancelada para voltar ao início");
    this.buttonByText("Solicitar agendamento de visita");
    return new HomePage(driver);
  }
}
