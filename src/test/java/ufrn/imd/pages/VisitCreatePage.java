package ufrn.imd.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VisitCreatePage extends VisitFormPage<VisitCreatePage> {
  public VisitCreatePage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected VisitCreatePage self() {
    return this;
  }

  public VisitCreatePage submit() {
    if (this.visitTime == null || this.visitTime.isBlank())
      this.visitTime = this.captureAutomaticTime();
    this.buttonByText("Cadastrar visita").click();
    logger.info("Cadastro de visita enviado (horário: " + this.visitTime + ")");
    return this;
  }

  public VisitCreatePage recentVisitCard(int totalVisitors) {
    return this.recentVisitCard(this.visitTime, totalVisitors);
  }

  public VisitCreatePage recentVisitCard(String expectedTime, int totalVisitors) {
    String visitorsLabel = totalVisitors == 1 ? "1 visitante" : totalVisitors + " visitantes";
    String timeLabel = expectedTime + " h";

    this.until(
      "cartão de visita recente \"" + timeLabel + " • " + visitorsLabel + "\" não encontrado",
      ExpectedConditions.visibilityOfElementLocated(
        By.xpath(
          "//flt-semantics-host//*[self::flt-semantics and not(.//form)" +
            " and contains(normalize-space(), '" + timeLabel + "')" +
            " and contains(normalize-space(), '" + visitorsLabel + "')]"
        )
      )
    );

    logger.info("Cartão de visita recente verificado \"" + timeLabel + " • " + visitorsLabel + "\"");
    return this;
  }

  public HomePage cancel() {
    this.buttonByText("Cancelar").click();
    logger.info("Cadastro de visita cancelado para voltar ao início");
    this.buttonByText("Solicitar agendamento de visita");
    return new HomePage(driver);
  }
}
