package com.example.app;

import com.example.logging.Logger;
import com.example.config.ConfigManager;

public class Application {
    public static void main(String[] args) {
        Logger logger1 = Logger.getInstance();
        logger1.info("Mensagem do módulo 1");

        Logger logger2 = Logger.getInstance();
        logger2.warn("Mensagem do módulo 2");

        System.out.println("São iguais: " + (logger1 == logger2));

        ConfigManager cfg = ConfigManager.getInstance();
        String appName = cfg.getProperty("app.name", "AtividadeLog");
        String version = cfg.getProperty("app.version", "1.0");
        logger1.info("App name from config: " + appName + " v" + version);

        // Simula um erro
        logger1.error("Falha ao conectar no serviço X: timeout");
    }
}

