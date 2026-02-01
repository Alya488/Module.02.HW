// Использование параметризованных методов

public class DRY_1 {
    class Logger {

        public void log(String level, String message) {
            System.out.println(level + ": " + message);
        }
    }
}

 // Тут я заменила три разных метода (error, warning, info) в один метод, где просто log