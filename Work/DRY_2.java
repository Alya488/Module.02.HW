//Использование общих конфигурационных настроек

public class DRY_2 {
    class AppConfig {

        public static final String CONNECTION_STRING =
                "Server=myServer;Database=myDb;User Id=myUser;Password=myPass;";
    }
    class DatabaseService {

        public void connect() {

            String connectionString = AppConfig.CONNECTION_STRING;
        }
    }
    class LoggingService {

        public void log(String message) {

            String connectionString = AppConfig.CONNECTION_STRING;
        }
    }
}

//Здесь я создала один класс с подключением базы данных, чтобы он не повторялся в connect и log