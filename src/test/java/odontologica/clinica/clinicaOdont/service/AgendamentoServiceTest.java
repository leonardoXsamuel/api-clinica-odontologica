package odontologica.clinica.clinicaOdont.service;

import odontologica.clinica.clinicaOdont.dto.agendamento.AgendamentoCreateDTO;
import odontologica.clinica.clinicaOdont.model.Agendamento;
import odontologica.clinica.clinicaOdont.model.Dentista;
import odontologica.clinica.clinicaOdont.model.Paciente;
import odontologica.clinica.clinicaOdont.model.Servico;
import odontologica.clinica.clinicaOdont.repository.AgendamentoRepository;
import odontologica.clinica.clinicaOdont.service.validator.agendamento.AtualizaCampos;
import odontologica.clinica.clinicaOdont.service.validator.BuscaEntidadesPorId;
import odontologica.clinica.clinicaOdont.service.validator.ValidaConflito;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.List;

import static odontologica.clinica.clinicaOdont.model.enums.StatusAgendamento.CONFIRMADO;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AgendamentoServiceTest {

    @Mock
    private AtualizaCampos atualizaCampos;

    @Mock
    private ValidaConflito validaConflito;

    @Mock
    private AgendamentoRepository agendamentoRepository;

    @Mock
    private BuscaEntidadesPorId buscaEntidadesPorId;

    @InjectMocks
    private AgendamentoService agendamentoService;

    @Test
    @DisplayName("SUCESSO - retorna lista de agendamentos com sucesso.")
    void getAgendamentosSuccess() {
        AgendamentoCreateDTO a1 = new AgendamentoCreateDTO(LocalDateTime.now().plusDays(1),
                CONFIRMADO,
                1L,
                1L,
                1L);

        AgendamentoCreateDTO a2 = new AgendamentoCreateDTO(LocalDateTime.now().plusDays(4),
                CONFIRMADO,
                2L,
                2L,
                2L);

        Dentista dentista1 = mock(Dentista.class);
        Paciente paciente1 = mock(Paciente.class);
        Servico servico1 = mock(Servico.class);

        Dentista dentista2 = mock(Dentista.class);
        Paciente paciente2 = mock(Paciente.class);
        Servico servico2 = mock(Servico.class);

        Agendamento agendamento1 = new Agendamento(
                a1.dataHora(),
                a1.statusAgendamento(),
                dentista1,
                paciente1,
                servico1
        );

        Agendamento agendamento2 = new Agendamento(
                a2.dataHora(),
                a2.statusAgendamento(),
                dentista2,
                paciente2,
                servico2
        );

        List<Agendamento> agendamentoList = List.of(agendamento1, agendamento2);

        Assertions.assertEquals(2, agendamentoList.size());
        Assertions.assertEquals(a1.statusAgendamento(), agendamento1.getStatus());
        Assertions.assertNotNull(agendamento1.getDentista());
        Assertions.assertNotNull(agendamento1.getPaciente());
        Assertions.assertNotNull(agendamento1.getServico());
    }

//    @Test
//    @DisplayName("ERRO - erro ao retornar lista de agendamentos, lança RESOURCE NOT FOUND EXCEPTION.")
//    void getAgendamentosErrorThrowsRNFE() {
//        // ARRANGE
//        when(agendamentoService.getAgendamentos()).thenReturn(List.of());
//
//        // ACT
//        agendamentoService.getAgendamentos();
//
//        // ASSERT
//        Assertions.assertThrows(ResourceNotFoundException.class, () -> );
//        verify(agendamentoRepository).findAll();
//
//    }

    @Test
    void getAgendamentoById() {
    }

    @Test
    void getAgendamentosByStatus() {
    }

    @Test
    void getAgendamentosByDate() {
    }

    @Test
    void createAgendamento() {
    }

    @Test
    void createAgendamentos() {
    }

    @Test
    void updateAgendamentoById() {
    }

    @Test
    void deleteAgendamentoById() {
    }

    @Test
    void deleteAgendamentoByStatus() {
    }
}