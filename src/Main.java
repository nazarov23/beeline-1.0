public class Main {
    public static void main(String[] args) {
        // Начальный счет клиента
        int initialBalance = 100;

        // Сумма пополнения
        int replenishmentAmount = 1100;

        // Порог для получения бонуса
        int bonusThreshold = 1000;

        // Сумма за каждый полный 100 рублей для бонуса
        int rublesPerBonus = 100;

        // Переменная для хранения бонусных рублей
        int bonusRubles = 0;

        // Проверяем, превысила ли сумма пополнения порог
        if (replenishmentAmount > bonusThreshold) {
            // Рассчитываем бонусные рубли
            bonusRubles = replenishmentAmount / rublesPerBonus;
        }

        // Рассчитываем итоговую сумму на счету
        int finalBalance = initialBalance + replenishmentAmount + bonusRubles;

        // Выводим результаты
        System.out.println("Начальный счет: " + initialBalance + " рублей");
        System.out.println("Сумма пополнения: " + replenishmentAmount + " рублей");
        System.out.println("Бонусные рубли: " + bonusRubles + " рублей");
        System.out.println("Итоговый счет: " + finalBalance + " рублей");
    }
}