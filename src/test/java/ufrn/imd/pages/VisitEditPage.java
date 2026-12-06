package ufrn.imd.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class VisitEditPage extends VisitFormPage<VisitEditPage> {
  private static final By DETAIL_EDIT_BUTTON = By.xpath(
    "//*[@role='group']//*[@role='button' and (normalize-space()='Editar' or normalize-space(@aria-label)='Editar')]"
  );

  public VisitEditPage(WebDriver driver) {
    super(driver);
  }

  @Override
  protected VisitEditPage self() {
    return this;
  }

  public VisitEditPage submit() {
    this.buttonByText("Editar visita").click();
    logger.info("Edição de visita enviada");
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
        "modal de detalhes da visita não fechou",
        ExpectedConditions.invisibilityOfElementLocated(DETAIL_EDIT_BUTTON)
      );
    }
    this.buttonByText("Cadastrar visita");
    logger.info("Retornado à tela inicial após edição de visita");
    return new HomePage(driver);
  }

  public HomePage cancel() {
    this.buttonByText("Cancelar").click();
    this.confirmDialogIfPresent("Sim", Duration.ofSeconds(2));
    logger.info("Edição de visita cancelada");
    return this.backToHome();
  }
}
