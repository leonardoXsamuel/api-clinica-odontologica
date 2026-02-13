package odontologica.clinica.clinicaOdont.service.validator.agendamento;

import odontologica.clinica.clinicaOdont.dto.agendamento.AgendamentoUpdateDTO;
import odontologica.clinica.clinicaOdont.model.Agendamento;
import org.springframework.stereotype.Component;

@Component
public class AtualizaCampos {

    public void atualizarCampos(AgendamentoUpdateDTO novoAgendamento, Agendamento antigoAgendamento) {
        if (novoAgendamento.dataHora() != null) {
            antigoAgendamento.setDataHora(novoAgendamento.dataHora());
        } else {
            throw new IllegalArgumentException("Argumento não pode ser null!");
        }

        if (novoAgendamento.statusAgendamento() != null) {
            antigoAgendamento.setStatus(novoAgendamento.statusAgendamento());
        } else {
            throw new IllegalArgumentException("Argumento não pode ser null!");
        }
    }
}
