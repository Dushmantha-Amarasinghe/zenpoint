package zenpoint.logger;

import java.io.File;
import java.io.IOException;
import java.util.logging.Logger;
import java.util.logging.Level;
import java.util.logging.FileHandler;
import java.util.logging.SimpleFormatter;

public class Loggers {

    public static final Logger logger = Logger.getLogger(Loggers.class.getName());

    static {
        
        try {
             // Ensure the logs folder exists
            File logDir = new File("logs");
            if (!logDir.exists()) {
                if (logDir.mkdirs()) {
                    System.out.println("Logs directory created.");
                } else {
                    System.out.println("Failed to create logs directory.");
                }
            }
            FileHandler handler = new FileHandler("logs/app.log", true);
            handler.setFormatter(new SimpleFormatter());
            logger.addHandler(handler);
            
        } catch (IOException | SecurityException e) {
            Logger.getLogger(Loggers.class.getName()).log(Level.SEVERE, null, e);
        }

    }
}
