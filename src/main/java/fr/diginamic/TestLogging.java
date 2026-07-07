package fr.diginamic;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import fr.diginamic.services.AppService;

public class TestLogging {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(TestLogging.class);

    public static void main(String[] args) {

        LOGGER.info("Bienvenue dans le TP Logback !");

        AppService service = new AppService();

        service.executer("Bonjour");

    }

}

