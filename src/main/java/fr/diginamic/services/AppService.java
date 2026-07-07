package fr.diginamic.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class AppService {

    private static final Logger LOGGER =
            LoggerFactory.getLogger(AppService.class);

    public void executer(String parametre) {

        LOGGER.debug("Début du traitement");

        LOGGER.info("Paramètre reçu : {}", parametre);

        LOGGER.info("Fin du traitement");

    }

}
















