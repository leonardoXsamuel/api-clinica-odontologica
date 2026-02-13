package odontologica.clinica.clinicaOdont.service.validator.paciente;

import odontologica.clinica.clinicaOdont.dto.paciente.PacienteUpdateDTO;
import odontologica.clinica.clinicaOdont.model.Paciente;
import org.springframework.stereotype.Component;

@Component
public class AtualizarAtributosPaciente {

    public void atualizarAtributos(Paciente antigoPaciente, PacienteUpdateDTO dto) {
        antigoPaciente.setNome(dto.nome());
        antigoPaciente.setTelefone(dto.telefone());
        antigoPaciente.setEmail(dto.email());
        antigoPaciente.setDataNascimento(dto.dataNascimento());
        antigoPaciente.setCpf(dto.cpf());
    }

}
