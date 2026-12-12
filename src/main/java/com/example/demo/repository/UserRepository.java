package com.example.demo.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.UserView;
import com.example.demo.model.User;

import lombok.RequiredArgsConstructor;

@Repository 
@RequiredArgsConstructor 
public class UserRepository {
    private final JdbcClient db;

    /**
     * Method untuk mencari user berdasarkan username
     * @param username
     * @return {@code Optional<User>} yang berisi user jika ditemukan, {@code Optional.empty()} jika tidak ditemukan.
     */
    public Optional<User> findByUsername(String username) {
        return db.sql("SELECT * FROM Users WHERE username = :username")
            .param("username", username)
            .query(User.class)
            .optional();
    }

    /**
     * Method untuk mencari user berdasarkan id
     * @param id
     * @return {@code Optional<User>} yang berisi user jika ditemukan, {@code Optional.empty()} jika tidak ditemukan.
     */
    public Optional<User> findById(Long id) {
        return db.sql("SELECT * FROM Users WHERE id = :id")
            .param("id", id)
            .query(User.class)
            .optional();
    }

    /**
     * Method untuk menyimpan user baru ke database
     * @param user 
     * @return {@code Long} yang berisi id user yang baru disimpan
     */
    public Long save(User user) {
        Long userId = db.sql(
                "INSERT INTO Users (username, password_hash, full_name, role) VALUES (:username, :password_hash, :full_name, CAST(:role AS user_role)) RETURNING id")
                .param("username", user.getUsername())
                .param("password_hash", user.getPasswordHash())
                .param("full_name", user.getFullName())
                .param("role", user.getRole().name())
                .query(Long.class)
                .single();

        return userId;
    }

    /**
     * Method untuk mencari user dengan filter dan ordering tertentu. admin di exclude dari pencarian
     * @param keyword
     * @param sortBy
     * @param dir
     * @param limit
     * @param offset
     * @return list of users, atau kosong jika tidak ditemukan
     */
    public List<UserView> findUsers(String keyword, String sortBy, String dir, int limit, int offset) {
        Map<String, Object> params = new HashMap<>();
        String where = "WHERE u.role = 'USER' "; // filter admin
        
        if (keyword != null && !keyword.isBlank()) {
            params.put("keyword", "%" + keyword.trim() + "%");
            where += "AND (u.username ILIKE :keyword OR u.full_name ILIKE :keyword) ";
        }

        String sortCol = "fullName".equalsIgnoreCase(sortBy) ? "LOWER(u.full_name)" : "LOWER(u.username)";
        String direction = "desc".equalsIgnoreCase(dir) ? "DESC" : "ASC";

        String sql = "SELECT u.id, u.username, u.full_name, COUNT(i.id) AS jumlah_memori FROM Users u LEFT JOIN Images i ON i.user_id = u.id "
            + where
            + "GROUP BY u.id, u.username, u.full_name ORDER BY " 
            + sortCol + " "
            + direction + ", u.id "
            + direction + " LIMIT :limit OFFSET :offset";
        
        return db.sql(sql)
            .params(params)
            .param("limit", limit)
            .param("offset", offset)
            .query(UserView.class)
            .list();
    }

    /**
     * Method untuk menghitung jumlah user yang terdaftar
     * @param keyword
     * @return long jumlah user
     */
    public long countUsers(String keyword) {
        Map<String, Object> params = new HashMap<>();
        String where = "WHERE u.role = 'USER' ";

        if (keyword != null && !keyword.isBlank()) {
            params.put("keyword", "%" + keyword.trim() + "%");
            where += "AND (u.username ILIKE :keyword OR u.full_name ILIKE :keyword)";
        }

        return db.sql("SELECT COUNT(*) FROM Users u " + where)
            .params(params)
            .query(Long.class)
            .single();
    }

    /**
     * Method untuk delete user yang ada
     * @param id
     * @return jumlah baris db yang diganti (kalo 0 artinya tidak ada yg di delete/error)
     */
    public int deleteById(Long id) {
        return db.sql("DELETE FROM Users WHERE id = :id AND role = 'USER'")
            .param("id", id)
            .update();
    }
}
