package odontologica.clinica.clinicaOdont.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;


@Service
public class EmailService {

    private final JavaMailSender javaMailSender;

    public EmailService(JavaMailSender javaMailSender) {
        this.javaMailSender = javaMailSender;
    }

    public void confirmarConsultaParaDentista(String nomeDentista, String emailDestinatario, LocalDateTime dataHoraAgendamento, String nomeServico) {
        System.out.println("Olá, " + nomeDentista + "!");
        System.out.println("Você possui um serviço de: " + nomeServico + " marcado para: " + dataHoraAgendamento);
        
//        javaMailSender.send(mimeMessage -> mimeMessage);

    }

    public void confirmarConsultaParaPaciente(String nomePaciente, String nomeDentista, String emailDestinatario, LocalDateTime dataHoraAgendamento, String nomeServico) {

        System.out.println("Olá, " + nomePaciente + "!");
        System.out.println("Confirmada a sua consulta de " + nomeServico + " às: " + dataHoraAgendamento);
        System.out.println("com o dentista: " + nomeDentista);

    }

}
