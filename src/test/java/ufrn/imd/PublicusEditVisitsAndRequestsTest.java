package ufrn.imd;

import java.time.DayOfWeek;
import java.time.LocalDate;
import org.junit.jupiter.api.Test;
import ufrn.imd.abstracts.GenericWebTest;
import ufrn.imd.pages.VisitCreatePage;
import ufrn.imd.pages.HomePage;
import ufrn.imd.pages.LoginPage;

/**
 * Classe de testes automatizados E2E para a funcionalidade de edição de visitas
 * e solicitações de agendamento no sistema Publicus.
 * Extende {@link GenericWebTest} para prover a infraestrutura de suporte aos
 * testes Web.
 */
public class PublicusEditVisitsAndRequestsTest extends GenericWebTest {

  /**
   * URL inicial do ambiente de testes do sistema Publicus.
   */
  private final String url = "https://testeihc.imd.ufrn.br/publicus/";

  /**
   * Representação auxiliar do estado de uma visita criada durante a execução de
   * um teste.
   *
   * @param home Instância da {@link HomePage} associada.
   * @param time Horário cadastrado para a visita.
   * @param totalVisitors Total acumulado de visitantes na visita.
   */
  private record CreatedVisit(
    HomePage home,
    String time,
    int totalVisitors
  ) {}

  /**
   * Representação auxiliar do estado de um agendamento criado durante a execução
   * de um teste.
   *
   * @param home Instância da {@link HomePage} associada.
   * @param date Data agendada para a visita.
   * @param time Horário agendado.
   * @param institution Nome da instituição responsável.
   * @param schoolYears Descrição simplificada dos anos/séries escolares.
   * @param totalVisitors Total de visitantes previstos para o agendamento.
   */
  private record CreatedAppointment(
    HomePage home,
    LocalDate date,
    String time,
    String institution,
    String schoolYears,
    int totalVisitors
  ) {}

  /**
   * Cria uma visita individual para ser utilizada como pré-condição nos testes de
   * edição.
   *
   * @param home Instância da página inicial do sistema.
   * @param visitors Quantidade de visitantes adultos.
   * @param childrenOrTeens Quantidade de crianças ou adolescentes.
   * @param notes Observações adicionais sobre a visita.
   * 
   * @return Um registro {@link CreatedVisit} contendo os dados da visita gerada.
   */
  private CreatedVisit createSingleVisitForEdit(HomePage home, int visitors, int childrenOrTeens, String notes) {
    VisitCreatePage createVisit = home
      .createVisit()
      .singleVisit()
      .visitors(visitors)
      .childrenOrTeens(childrenOrTeens)
      .notes(notes)
      .submit();

    int totalVisitors = visitors + childrenOrTeens;
    String visitTime = createVisit.visitTime();
    HomePage homePage = createVisit
      .recentVisitCard(totalVisitors)
      .cancel();

    return new CreatedVisit(homePage, visitTime, totalVisitors);
  }

  /**
   * Cria uma solicitação de agendamento pendente para ser utilizada como
   * pré-condição nos testes de edição.
   *
   * @param home Instância da página inicial do sistema.
   * @param date Data solicitada para o agendamento.
   * @param time Horário solicitado.
   * @param institution Nome da instituição solicitante.
   * @param childrenOrTeens Quantidade de crianças ou adolescentes previstos.
   * @param adults Quantidade de adultos acompanhantes.
   * @param educators Quantidade de educadores responsáveis.
   * @param notes Observações gerais sobre a solicitação.
   * 
   * @return Um registro {@link CreatedAppointment} contendo os dados da
   *   solicitação gerada.
   */
  private CreatedAppointment createPendingAppointmentForEdit(
    HomePage home,
    LocalDate date,
    String time,
    String institution,
    int childrenOrTeens,
    int adults,
    int educators,
    String notes
  ) {
    HomePage homePage = home
      .requestAppointment()
      .date(date)
      .time(time)
      .institution(institution)
      .educationLevels("Ensino fundamental")
      .schoolYears(
        "4° do Ensino Fundamental",
        "5° do Ensino Fundamental"
      )
      .ageGroups("6-14")
      .childrenOrTeens(childrenOrTeens)
      .adults(adults)
      .educators(educators)
      .visitObjective("Atividade pedagógica de ciências")
      .interestTopics("Paleontologia e biodiversidade")
      .desiredSpaces("Exposição permanente")
      .desiredServices("Visita mediada")
      .preparatoryActivities("Aula introdutória em sala")
      .postVisitActivities("Produção de relatório pelos alunos")
      .notes(notes)
      .submit();

    int totalVisitors = childrenOrTeens + adults + educators;
    return new CreatedAppointment(
      homePage,
      date,
      time,
      institution,
      "4° e 5° do EF",
      totalVisitors
    );
  }

  /**
   * Testa a função de editar Visita Realizada por meio do perfil do
   * recepcionista.
   * <p>
   * Cria uma nova instância de visita e em seguida executa a edição dos dados.
   */
  @Test
  void mustEditVisitAsRecepcionist() {
    HomePage home = new LoginPage(driver)
      .navigate(url)
      .login("rec", "r")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios"
      );

    CreatedVisit created = this.createSingleVisitForEdit(
      home,
      3,
      1,
      "Visita cadastrada para edição (recepcionista)"
    );

    created.home()
      .editRecentVisit(LocalDate.now(), created.time(), created.totalVisitors())
      .visitors(5)
      .childrenOrTeens(2)
      .notes("Visita editada via teste automatizado (recepcionista)")
      .submit()
      .toast("Visita editada com sucesso.")
      .backToHome()
      .recentVisitCard(LocalDate.now(), created.time(), 7);
  }

  /**
   * Testa a função de editar Visita Realizada por meio do perfil do recepcionista
   * utilizando uma visita já pré-existente exibida na tela inicial.
   */
  @Test
  void mustEditExistedVisitAsRecepcionist() {
    new LoginPage(driver)
      .navigate(url)
      .login("rec", "r")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas",
        "Responsáveis",
        "Relatórios"
      )
      .editAnyRecentVisit()
      .visitors(5)
      .childrenOrTeens(2)
      .notes("Visita editada via teste automatizado (recepcionista)")
      .submit()
      .toast("Visita editada com sucesso.")
      .backToHome();
  }

  /**
   * Testa a função de editar Visita Realizada por meio do perfil do
   * administrador.
   * <p>
   * Cria uma nova instância de visita e em seguida executa a edição dos dados.
   */
  @Test
  void mustEditVisitAsAdmin() {
    HomePage home = new LoginPage(driver)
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

    CreatedVisit created = this.createSingleVisitForEdit(
      home,
      3,
      1,
      "Visita cadastrada para edição (administrador)"
    );

    created.home()
      .editRecentVisit(LocalDate.now(), created.time(), created.totalVisitors())
      .visitors(5)
      .childrenOrTeens(2)
      .notes("Visita editada via teste automatizado (administrador)")
      .submit()
      .toast("Visita editada com sucesso.")
      .backToHome()
      .recentVisitCard(LocalDate.now(), created.time(), 7);
  }

  /**
   * Testa a função de editar solicitação de agendamento por meio do perfil do
   * responsável.
   * <p>
   * Cria uma nova solicitação de visita e em seguida executa a edição dos dados.
   */
  @Test
  void mustEditRequestVisitAsResponsible() {
    LocalDate date = this.nextDateExcluding(DayOfWeek.SUNDAY, DayOfWeek.MONDAY);

    HomePage home = new LoginPage(driver)
      .navigate(url)
      .login("f", "f")
      .menus(
        "Início",
        "Agendamentos",
        "Visitas"
      );

    CreatedAppointment created = this.createPendingAppointmentForEdit(
      home,
      date,
      "09:00",
      "Marista",
      10,
      2,
      1,
      "Solicitação cadastrada para edição (responsável)"
    );

    created.home()
      .editPendingAppointment(
        created.date(),
        created.time(),
        created.institution(),
        created.schoolYears(),
        created.totalVisitors()
      )
      .childrenOrTeens(12)
      .adults(3)
      .notes("Solicitação editada via teste automatizado (responsável)")
      .submit()
      .toast("Agendamento editado com sucesso.")
      .backToHome()
      .pendingAppointmentCard(
        created.date(),
        created.time(),
        created.institution(),
        created.schoolYears(),
        16
      );
  }
}