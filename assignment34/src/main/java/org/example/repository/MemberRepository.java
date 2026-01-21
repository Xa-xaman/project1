package org.example.repository;

import org.example.model.Member;
import org.example.util.DatabaseConfig;
import java.sql.*;

public class MemberRepository {

    public Member findById(int id) {
        String sql = "SELECT * FROM members WHERE id = ?";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setInt(1, id);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                // Предполагаем, что в твоем классе Member есть такой конструктор
                return new Member(
                        (long) rs.getInt("id"),
                        rs.getString("full_name"),
                        rs.getString("tier"),
                        rs.getDate("expiry_date").toLocalDate()
                );
            }
        } catch (SQLException e) {
            System.err.println("Ошибка при чтении из БД: " + e.getMessage());
        }
        return null;
    }
    public void logVisit(Long memberId, String zone) {
        String sql = "INSERT INTO access_history (member_id, zone_visited) VALUES (?, ?)";

        try (Connection conn = DatabaseConfig.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setLong(1, memberId);
            stmt.setString(2, zone);
            stmt.executeUpdate();
            System.out.println("Система: Посещение успешно записано в историю.");

        } catch (SQLException e) {
            System.err.println("Ошибка при сохранении истории: " + e.getMessage());
        }
    }
}