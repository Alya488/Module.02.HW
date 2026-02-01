// Избегание избыточного использования исключений

public class KISS_3 {
    public int divide(int a, int b) {
        if (b == 0) {
            return 0;
        }

        return a / b;
    }
}

// Здесь я использовала if else, вместо try catch
