package ufrn.imd;

import org.junit.jupiter.api.Test;
import ufrn.imd.abstracts.GenericWebTest;
import ufrn.imd.pages.LoginPage;

public class PublicusLoginTest extends GenericWebTest {
  private final String url = "https://testeihc.imd.ufrn.br/publicus/";

  @Test
  void mustLoginAsRecepcionist() {
    LoginPage login = new LoginPage(driver);

    login
      .navigate(url)
      .login("rec", "r")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios"
      );
  }

  @Test
  void mustLoginAsResponsible() {
    LoginPage login = new LoginPage(driver);

    login
      .navigate(url)
      .login("f", "f")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas"
      );
  }

  @Test
  void mustLoginAsAdmin() {
    LoginPage home = new LoginPage(driver);

    home
      .navigate(url)
      .login("administrador", "publicus")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios",
        "Configurações",
        "Colaboradores"
      );
  }
}
