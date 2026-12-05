package ufrn.imd.pages;

import java.time.LocalDate;
import org.openqa.selenium.By;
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

  public CreateVisitPage createVisit() {
    this.buttonByText("Cadastrar visita").click();
    logger.info("Iniciando cadastro de nova visita");
    return new CreateVisitPage(driver);
  }

  public RequestAppointmentPage requestAppointment() {
    this.buttonByText("Solicitar agendamento de visita").click();
    logger.info("Iniciando solicitação de agendamento de visita");
    return new RequestAppointmentPage(driver);
  }

  public HomePage pendingAppointmentCard(
    LocalDate date,
    String expectedTime,
    String institution,
    String schoolYears,
    int totalVisitors
  ) {
    String dateLabel = date.getDayOfMonth() + " " + MONTHS_PT[date.getMonthValue() - 1] + " " + date.getYear();
    String timeLabel = expectedTime + " h";
    String visitorsLabel = totalVisitors == 1 ? "1 visitante" : totalVisitors + " visitantes";

    this.until(
      "cartão de agendamento pendente \"" + dateLabel + " • " + timeLabel + " - " + institution + "\" não encontrado",
      ExpectedConditions.visibilityOfElementLocated(
        By.xpath(
          "//flt-semantics-host//*[@role='button'" +
            " and (contains(normalize-space(), 'Agendamento solicitado') or contains(normalize-space(@aria-label), 'Agendamento solicitado'))" +
            " and (contains(normalize-space(), '" + dateLabel + "') or contains(normalize-space(@aria-label), '" + dateLabel + "'))" +
            " and (contains(normalize-space(), '" + timeLabel + "') or contains(normalize-space(@aria-label), '" + timeLabel + "'))" +
            " and (contains(normalize-space(), '" + institution + "') or contains(normalize-space(@aria-label), '" + institution + "'))" +
            " and (contains(normalize-space(), '" + schoolYears + "') or contains(normalize-space(@aria-label), '" + schoolYears + "'))" +
            " and (contains(normalize-space(), '" + visitorsLabel + "') or contains(normalize-space(@aria-label), '" + visitorsLabel + "'))]"
        )
      )
    );

    logger.info(
      "Cartão de agendamento pendente verificado \"" + dateLabel + " • " + timeLabel + " - " + institution + " (" + visitorsLabel + ")\""
    );
    return this;
  }
}
