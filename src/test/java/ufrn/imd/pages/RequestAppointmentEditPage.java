package ufrn.imd.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class RequestAppointmentEditPage extends RequestAppointmentFormPage<RequestAppointmentEditPage> {
  private static final By DETAIL_EDIT_BUTTON = By.xpath(
    "//*[@role='group']//*[@role='button' and (normalize-space()='Editar' or normalize-space(@aria-label)='Editar')]"
  );

  public RequestAppointmentEditPage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected RequestAppointmentEditPage self() {
    return this;
  }

  public RequestAppointmentEditPage submit() {
    this.buttonByText("Editar solicitação de agendamento").click();
    logger.info("Edição de solicitação de agendamento enviada");
    this.buttonByText("Editar");
    return this;
  }

  public HomePage backToHome() {
    if (this.waitBriefly(Duration.ofSeconds(2), d -> !d.findElements(DETAIL_EDIT_BUTTON).isEmpty())) {
      this.until(
        "botão fechar do modal de detalhes não encontrado",
        ExpectedConditions.elementToBeClickable(
          By.xpath("(//flt-semantics-host//*[@role='group'][1]//*[@role='button'])[3]")
        )
      ).click();
      this.until(
        "modal de detalhes do agendamento não fechou",
        ExpectedConditions.invisibilityOfElementLocated(DETAIL_EDIT_BUTTON)
      );
    }
    this.buttonByText("Solicitar agendamento de visita");
    logger.info("Retornado à tela inicial após edição de solicitação de agendamento");
    return new HomePage(driver);
  }

  public HomePage cancel() {
    this.buttonByText("Cancelar").click();
    this.confirmDialogIfPresent("Sim", Duration.ofSeconds(2));
    logger.info("Edição de solicitação de agendamento cancelada");
    return this.backToHome();
  }
}
