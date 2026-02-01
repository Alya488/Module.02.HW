// Добавление ненужных настроек или конфигураций

public class YAGNI_2 {
    public class FileReader {
        public String readFile(String filePath) {
            return "file content";
        }
    }
}

// Я убрала использование буфером и изменять его детали, благодаря этому if else больше не нужен