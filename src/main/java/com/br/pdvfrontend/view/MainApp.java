package com.br.pdvfrontend.view;

import com.br.pdvfrontend.service.PessoaService;
import com.formdev.flatlaf.FlatLightLaf;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.web.client.RestTemplate;

import javax.swing.*;

@SpringBootApplication(scanBasePackages = "com.br.pdvfrontend")
public class MainApp {

    public static void main(String[] args) {
        ConfigurableApplicationContext context = new SpringApplicationBuilder(MainApp.class)
                .headless(false) // Permite que o AWT (Swing) seja iniciado
                .run(args);
        try {
            UIManager.setLookAndFeel(new FlatLightLaf());
        } catch (Exception e) {
            e.printStackTrace();
        }

        SwingUtilities.invokeLater(() -> {
            PessoaList frame = context.getBean(PessoaList.class);
            frame.setVisible(true);
        });
    }
    @Bean
    public RestTemplate restTemplate() {
        return new RestTemplate();
    }
}