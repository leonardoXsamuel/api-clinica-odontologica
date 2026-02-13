package odontologica.clinica.clinicaOdont.service.validator.agendamento;

import odontologica.clinica.clinicaOdont.dto.agendamento.AgendamentoUpdateDTO;
import odontologica.clinica.clinicaOdont.model.Agendamento;
import odontologica.clinica.clinicaOdont.model.Dentista;
import odontologica.clinica.clinicaOdont.model.Paciente;
import odontologica.clinica.clinicaOdont.model.Servico;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static odontologica.clinica.clinicaOdont.model.enums.StatusAgendamento.CONCLUIDO;
import static odontologica.clinica.clinicaOdont.model.enums.StatusAgendamento.PENDENTE;

@ExtendWith(MockitoExtension.class)
class AtualizaCamposTest {

    //    @Mock
    @InjectMocks
    AtualizaCampos atualizaCampos;

    Dentista dentista = new Dentista();
    Paciente paciente = new Paciente();
    Servico servico = new Servico();

    @DisplayName("Deve atualizar dataHora e status quando vierem no DTO")
    @Test
    void sucessoAoAtualizarCampos() {
        // ARRANGE
        Agendamento agendamentoAntigo = new Agendamento(
                LocalDateTime.now().plusHours(2),
                PENDENTE,
                dentista,
                paciente,
                servico);

        AgendamentoUpdateDTO dto = new AgendamentoUpdateDTO(
                LocalDateTime.now().plusDays(1),
                CONCLUIDO,
                dentista.getId(),
                paciente.getId(),
                servico.getId());
        // ACT
        atualizaCampos.atualizarCampos(dto, agendamentoAntigo);

        // ASSERT
        Assertions.assertEquals(agendamentoAntigo.getDataHora(), dto.dataHora());
        Assertions.assertEquals(agendamentoAntigo.getStatus(), dto.statusAgendamento());
    }
}