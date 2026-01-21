package org.example;

import org.example.model.Member;
import org.example.repository.MemberRepository;
import org.example.service.AccessService;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        MemberRepository repository = new MemberRepository();
        AccessService accessService = new AccessService();

        System.out.println("=== СИСТЕМА КОНТРОЛЯ ДОСТУПА В ЗАЛ ===");
        System.out.print("Введите ID участника из базы (например, 1): ");
        int id = scanner.nextInt();
        scanner.nextLine(); // очистка буфера

        // 1. Получаем данные из PostgreSQL
        Member member = repository.findById(id);

        if (member != null) {
            System.out.println("Найден клиент: " + member.getName() + " (Тариф: " + member.getTier() + ")");
            System.out.print("В какую зону пытается войти? (GYM/SAUNA/POOL): ");
            String zone = scanner.nextLine();

            // 2. Бизнес-логика: проверяем возможность входа
            String accessResult = accessService.checkAccess(member, zone);

            System.out.println("--------------------------------");
            System.out.println("РЕЗУЛЬТАТ: " + accessResult);
            System.out.println("--------------------------------");

            // 3. НОВАЯ ЛОГИКА: Если доступ разрешен, записываем это в таблицу истории
            if (accessResult.startsWith("ДОСТУП РАЗРЕШЕН")) {
                repository.logVisit(member.getId(), zone);
            }

        } else {
            System.out.println("Ошибка: Пользователь с ID " + id + " не зарегистрирован в системе!");
        }
    }
}