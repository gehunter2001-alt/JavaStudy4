public class AgeComparator {
    public class Main {
        public static void main(String[] args) {
            // Возрасты трёх людей
            int vasyaAge = 29;
            int katyaAge = 14;
            int mishaAge = 36;

            // Переменные для хранения результатов
            int min = -1;    // минимальный возраст
            int middle = -1; // средний возраст
            int max = -1;    // максимальный возраст

            // Определяем минимальный возраст
            if (vasyaAge <= katyaAge && vasyaAge <= mishaAge) {
                min = vasyaAge;
            } else if (katyaAge <= vasyaAge && katyaAge <= mishaAge) {
                min = katyaAge;
            } else {
                min = mishaAge;
            }

            // Определяем максимальный возраст
            if (vasyaAge >= katyaAge && vasyaAge >= mishaAge) {
                max = vasyaAge;
            } else if (katyaAge >= vasyaAge && katyaAge >= mishaAge) {
                max = katyaAge;
            } else {
                max = mishaAge;
            }

            // Определяем средний возраст
            // Средний - это тот, который не является ни минимальным, ни максимальным
            if ((vasyaAge != min && vasyaAge != max) ||
                    (vasyaAge == katyaAge && vasyaAge == mishaAge) ||
                    (vasyaAge == min && vasyaAge == max)) {
                middle = vasyaAge;
            } else if ((katyaAge != min && katyaAge != max) ||
                    (katyaAge == min && katyaAge == max)) {
                middle = katyaAge;
            } else {
                middle = mishaAge;
            }

            // Выводим результаты
            System.out.println("Minimal age: " + min);
            System.out.println("Middle age: " + middle);
            System.out.println("Maximal age: " + max);
        }
    }
}
