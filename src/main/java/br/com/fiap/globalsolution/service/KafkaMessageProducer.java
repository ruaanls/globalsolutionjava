package br.com.fiap.globalsolution.service;


import br.com.fiap.globalsolution.DTO.CandidateProfileDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class KafkaMessageProducer {

    private static final Logger log = LoggerFactory.getLogger(KafkaMessageProducer.class);

    private final KafkaTemplate<String, CandidateProfileDTO> produtoKafkaTemplate;

    public KafkaMessageProducer(KafkaTemplate<String, CandidateProfileDTO> produtoKafkaTemplate) {
        this.produtoKafkaTemplate = produtoKafkaTemplate;
    }


    public void sendApplication(CandidateProfileDTO evento, String topicName) {
        CompletableFuture<SendResult<String, CandidateProfileDTO>> future = produtoKafkaTemplate.send(topicName, evento);
                future.whenComplete((result, ex) -> {
                    if (ex == null) {
                        log.info("Evento de aplicação para vaga enviado com sucesso: Nome do candidato {} para o tópico '{}', offset: {}",
                                evento.getName(),
                                result.getRecordMetadata().topic(),
                                result.getRecordMetadata().offset());

                    } else {
                        log.error("Falha ao enviar evento de produto: {}", ex.getMessage());
                    }
                });
    }


}
