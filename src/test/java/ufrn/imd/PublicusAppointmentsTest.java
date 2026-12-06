package ufrn.imd;

import java.time.DayOfWeek;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import ufrn.imd.abstracts.GenericWebTest;
import ufrn.imd.pages.LoginPage;

public class PublicusAppointmentsTest extends GenericWebTest {
  private final String url = "https://testeihc.imd.ufrn.br/publicus/";

  @Test
  void mustRequestAppointmentAsRecepcionist() {
    LoginPage login = new LoginPage(driver);
    LocalDate date = this.nextDateExcluding(DayOfWeek.SUNDAY, DayOfWeek.MONDAY);

    login
      .navigate(url)
      .login("rec", "r")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios"
      )
      .requestAppointment()
      .date(date)
      .time("09:00")
      .responsible("Daniel Marques")
      .educationLevels("Ensino fundamental")
      .schoolYears(
        "4° do Ensino Fundamental",
        "5° do Ensino Fundamental"
      )
      .ageGroups("6-14")
      .childrenOrTeens(10)
      .adults(2)
      .educators(1)
      .specialNeedsVisitors(1)
      .specialNeedsTypes("Auditiva")
      .accessibilityResources("Intérprete de Libras")
      .visitObjective("Atividade pedagógica de ciências")
      .interestTopics("Paleontologia e biodiversidade")
      .desiredSpaces("Exposição permanente")
      .desiredServices("Visita mediada")
      .preparatoryActivities("Aula introdutória em sala")
      .postVisitActivities("Produção de relatório pelos alunos")
      .notes("Agendamento solicitado via teste automatizado (recepcionista)")
      .submit()
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios"
      )
      .pendingAppointmentCard(
        date,
        "09:00",
        "Conteporâneo",
        "4° e 5° do EF",
        13
      );
  }
}
