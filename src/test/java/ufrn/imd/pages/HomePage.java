package ufrn.imd.pages;

import java.time.LocalDate;
import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import ufrn.imd.abstracts.GenericPageWithMenu;

public class HomePage extends GenericPageWithMenu<HomePage> {
  private static final String[] MONTHS_PT = {
    "JAN", "FEV", "MAR", "ABR", "MAI", "JUN",
    "JUL", "AGO", "SET", "OUT", "NOV", "DEZ"
  };

  public HomePage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected HomePage self() {
    return this;
  }

  public VisitCreatePage createVisit() {
    this.buttonByText("Cadastrar visita").click();
    logger.info("Iniciando cadastro de nova visita");
    return new VisitCreatePage(driver);
  }

  public RequestAppointmentCreatePage requestAppointment() {
    this.buttonByText("Solicitar agendamento de visita").click();
    logger.info("Iniciando solicitação de agendamento de visita");
    return new RequestAppointmentCreatePage(driver);
  }

  private String formatDateLabel(LocalDate date) {
    return date.getDayOfMonth() + " " + MONTHS_PT[date.getMonthValue() - 1] + " " + date.getYear();
  }

  private String formatVisitorsLabel(int totalVisitors) {
    return totalVisitors == 1 ? "1 visitante" : totalVisitors + " visitantes";
  }

  private By pendingAppointmentCardLocator(
    LocalDate date,
    String expectedTime,
    String institution,
    String schoolYears,
    int totalVisitors
  ) {
    String dateLabel = this.formatDateLabel(date);
    String timeLabel = expectedTime + " h";
    String visitorsLabel = this.formatVisitorsLabel(totalVisitors);

    return By.xpath(
      "//flt-semantics-host//*[@role='button'" +
        " and (contains(normalize-space(), 'Agendamento solicitado') or contains(normalize-space(@aria-label), 'Agendamento solicitado'))"
        +
        " and (contains(normalize-space(), '" + dateLabel + "') or contains(normalize-space(@aria-label), '" + dateLabel
        + "'))" +
        " and (contains(normalize-space(), '" + timeLabel + "') or contains(normalize-space(@aria-label), '" + timeLabel
        + "'))" +
        " and (contains(normalize-space(), '" + institution + "') or contains(normalize-space(@aria-label), '"
        + institution + "'))" +
        " and (contains(normalize-space(), '" + schoolYears + "') or contains(normalize-space(@aria-label), '"
        + schoolYears + "'))" +
        " and (contains(normalize-space(), '" + visitorsLabel + "') or contains(normalize-space(@aria-label), '"
        + visitorsLabel + "'))]"
    );
  }

  private By recentVisitCardLocator(LocalDate date, String expectedTime, int totalVisitors) {
    String dateLabel = this.formatDateLabel(date);
    String timeLabel = expectedTime + " h";
    String visitorsLabel = this.formatVisitorsLabel(totalVisitors);

    return By.xpath(
      "//flt-semantics-host//*[@role='button'" +
        " and (contains(normalize-space(), 'Visita realizada') or contains(normalize-space(@aria-label), 'Visita realizada'))"
        +
        " and (contains(normalize-space(), '" + dateLabel + "') or contains(normalize-space(@aria-label), '" + dateLabel
        + "'))" +
        " and (contains(normalize-space(), '" + timeLabel + "') or contains(normalize-space(@aria-label), '" + timeLabel
        + "'))" +
        " and (contains(normalize-space(), '" + visitorsLabel + "') or contains(normalize-space(@aria-label), '"
        + visitorsLabel + "'))]"
    );
  }

  private void clickRetryingStale(String description, By locator) {
    for (int attempt = 0; attempt < 3; attempt++) {
      try {
        this.until(description, ExpectedConditions.elementToBeClickable(locator)).click();
        return;
      } catch (StaleElementReferenceException e) {
        if (attempt == 2)
          throw e;
      }
    }
  }

  private void openEditFromCard(String description, By cardLocator) {
    this.clickRetryingStale(description, cardLocator);
    this.clickRetryingStale(
      "botão \"Editar\" nos detalhes do cartão não encontrado",
      By.xpath(
        "//*[@role='group']//*[@role='button' and (normalize-space()='Editar' or normalize-space(@aria-label)='Editar')]"
      )
    );
  }

  public HomePage pendingAppointmentCard(
    LocalDate date,
    String expectedTime,
    String institution,
    String schoolYears,
    int totalVisitors
  ) {
    String dateLabel = this.formatDateLabel(date);
    String timeLabel = expectedTime + " h";
    String visitorsLabel = this.formatVisitorsLabel(totalVisitors);

    this.until(
      "cartão de agendamento pendente \"" + dateLabel + " • " + timeLabel + " - " + institution + "\" não encontrado",
      ExpectedConditions.visibilityOfElementLocated(
        this.pendingAppointmentCardLocator(date, expectedTime, institution, schoolYears, totalVisitors)
      )
    );

    logger.info(
      "Cartão de agendamento pendente verificado \"" + dateLabel + " • " + timeLabel + " - " + institution + " ("
        + visitorsLabel + ")\""
    );
    return this;
  }

  public RequestAppointmentEditPage editPendingAppointment(
    LocalDate date,
    String expectedTime,
    String institution,
    String schoolYears,
    int totalVisitors
  ) {
    this.openEditFromCard(
      "cartão de agendamento pendente não encontrado para edição",
      this.pendingAppointmentCardLocator(date, expectedTime, institution, schoolYears, totalVisitors)
    );
    logger.info("Iniciando edição de solicitação de agendamento pendente");
    return new RequestAppointmentEditPage(driver);
  }

  public HomePage recentVisitCard(LocalDate date, String expectedTime, int totalVisitors) {
    String dateLabel = this.formatDateLabel(date);
    String timeLabel = expectedTime + " h";
    String visitorsLabel = this.formatVisitorsLabel(totalVisitors);

    this.until(
      "cartão de visita realizada \"" + dateLabel + " • " + timeLabel + " (" + visitorsLabel + ")\" não encontrado",
      ExpectedConditions.visibilityOfElementLocated(
        this.recentVisitCardLocator(date, expectedTime, totalVisitors)
      )
    );

    logger
      .info("Cartão de visita realizada verificado \"" + dateLabel + " • " + timeLabel + " (" + visitorsLabel + ")\"");
    return this;
  }

  public VisitEditPage editRecentVisit(LocalDate date, String expectedTime, int totalVisitors) {
    this.openEditFromCard(
      "cartão de visita realizada não encontrado para edição",
      this.recentVisitCardLocator(date, expectedTime, totalVisitors)
    );
    logger.info("Iniciando edição de visita realizada");
    return new VisitEditPage(driver);
  }

  public VisitEditPage editAnyRecentVisit() {
    By anyRecentVisitLocator = By.xpath(
      "(//flt-semantics-host//*[@role='button'" +
        " and (contains(normalize-space(), 'Visita realizada') or contains(normalize-space(@aria-label), 'Visita realizada'))])[1]"
    );

    this.openEditFromCard(
      "nenhum cartão de visita realizada encontrado para edição",
      anyRecentVisitLocator
    );
    logger.info("Iniciando edição da primeira visita realizada encontrada");
    return new VisitEditPage(driver);
  }
}
