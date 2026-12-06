package ufrn.imd.pages;

import org.openqa.selenium.WebDriver;

public class RequestAppointmentCreatePage extends RequestAppointmentFormPage<RequestAppointmentCreatePage> {
  public RequestAppointmentCreatePage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected RequestAppointmentCreatePage self() {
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
