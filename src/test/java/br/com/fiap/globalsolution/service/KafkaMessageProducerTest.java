package br.com.fiap.globalsolution.service;

import br.com.fiap.globalsolution.DTO.CandidateProfileDTO;
import org.apache.kafka.clients.producer.RecordMetadata;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.kafka.support.SendResult;

import java.util.concurrent.CompletableFuture;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class KafkaMessageProducerTest {
    @Mock
    private KafkaTemplate<String, CandidateProfileDTO> kafkaTemplate;
    @InjectMocks
    private KafkaMessageProducer kafkaMessageProducer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testSendApplication() {
        CandidateProfileDTO dto = new CandidateProfileDTO();
        CompletableFuture<SendResult<String, CandidateProfileDTO>> future = mock(CompletableFuture.class);
        when(kafkaTemplate.send(anyString(), any(CandidateProfileDTO.class))).thenReturn(future);
        kafkaMessageProducer.sendApplication(dto, "applications-submitted");
        verify(kafkaTemplate, times(1)).send("applications-submitted", dto);
    }
}

