// Избегание ненужного использования LINQ

public class KISS_2 {
    public void printPositiveNumbers(int[] numbers) {
        if (numbers == null) return;

        for (int number : numbers) {
            if (number > 0) {
                System.out.println(number);
            }
        }
    }
}

// В этом коде, я убрала сортировку списка, так же убрала ненужное действия, в виде создания нового списка. И заменила на обычный цикл.
