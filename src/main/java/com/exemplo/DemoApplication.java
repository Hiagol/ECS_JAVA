package com.exemplo;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Random;

@SpringBootApplication
@RestController
public class DemoApplication {

    // Logger para demonstrar a injeção de logs no Datadog
    private static final Logger logger = LoggerFactory.getLogger(DemoApplication.class);
    private final Random random = new Random();

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        logger.info("Recebida requisição na rota raiz");
        return "Olá! O Datadog deve estar rastreando isso.";
    }

    @GetMapping("/processar")
    public String processarDados() throws InterruptedException {
        logger.info("Iniciando processamento simulado...");
        
        // Simula um trabalho variando entre 100ms e 500ms
        int tempoProcessamento = 100 + random.nextInt(400);
        Thread.sleep(tempoProcessamento);
        
        if (tempoProcessamento > 400) {
            logger.warn("O processamento demorou mais que o esperado: {}ms", tempoProcessamento);
        } else {
            logger.info("Processamento finalizado com sucesso em {}ms", tempoProcessamento);
        }
        
        return "Processado em " + tempoProcessamento + "ms";
    }

    @GetMapping("/erro")
    public String gerarErro() {
        logger.error("Simulando uma exceção para o APM capturar!");
        throw new RuntimeException("Erro simulado para teste do Datadog");
    }
}