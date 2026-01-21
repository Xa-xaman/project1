package org.example.service;

import org.example.model.Member;
import java.time.LocalDate;

public class AccessService {

    public String checkAccess(Member member, String zone) {
        // Логика 1: Проверка срока действия
        if (member.getExpiryDate().isBefore(LocalDate.now())) {
            return "ОТКАЗАНО: Абонемент истек!";
        }

        // Логика 2: Проверка прав доступа по зонам
        if (zone.equalsIgnoreCase("SAUNA") && !member.getTier().equals("VIP")) {
            return "ОТКАЗАНО: Сауна только для VIP клиентов.";
        }

        return "ДОСТУП РАЗРЕШЕН в зону: " + zone;
    }
}
