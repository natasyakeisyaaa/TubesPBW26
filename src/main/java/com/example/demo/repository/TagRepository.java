package com.example.demo.repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import com.example.demo.dto.TagView;
import com.example.demo.model.Tag;

import lombok.RequiredArgsConstructor;

@Repository 
@RequiredArgsConstructor 
public class TagRepository {
    private final JdbcClient db;

    public List<Tag> findAll() {
        return db.sql("SELECT id, name FROM Tag ORDER BY name ASC")
            .query(Tag.class)
            .list();
            
    }

    public List<Tag> findByImageId(Long imageId) {
        return db.sql("SELECT t.id, t.name FROM Tag t JOIN Image_Tag it ON it.tag_id = t.id WHERE it.image_id = :imageId ORDER BY t.name ASC")
            .param("imageId", imageId)
            .query(Tag.class)
            .list();
    }

    public long countExistingByIds(List<Long> tagIds) {
        if (tagIds == null || tagIds.isEmpty()) return 0L;

        return db.sql("SELECT COUNT(*) FROM Tag WHERE id IN (:tagIds)")
            .param("tagIds", tagIds)
            .query(Long.class)
            .single();
    }

    // untuk tags di halaman admin
    public List<TagView> findTags(String keyword, String dir, int limit, int offset) {
        Map<String, Object> params = new HashMap<>();
        String where = "";

        if (keyword != null && !keyword.isBlank()) {
            params.put("keyword", "%" + keyword.trim() + "%"); // pake logika LIKE
            where = "WHERE t.name ILIKE :keyword ";
        }

        String direction = "desc".equalsIgnoreCase(dir) ? "DESC" : "ASC"; // normalisasi agar semuanya full kapital untuk sql query
        String sql = "SELECT t.id, t.name AS nama, COUNT(it.image_id) AS jumlah_memori FROM tag t LEFT JOIN Image_Tag it ON it.tag_id = t.id "
            + where
            + "GROUP BY t.id, t.name ORDER BY LOWER(t.name) "
            + direction
            + ", t.id "
            + direction
            + " LIMIT :limit OFFSET :offset";

        return db.sql(sql)
            .params(params)
            .param("offset", offset)
            .param("limit", limit)
            .query(TagView.class)
            .list();
    }

    public long countTags(String keyword) {
        Map<String, Object> params = new HashMap<>();
        String where = "";

        if (keyword != null && !keyword.isBlank()) {
            params.put("keyword", "%" + keyword.trim() + "%");
            where = "WHERE t.name ILIKE :keyword";
        }

        return db.sql("SELECT COUNT(*) FROM Tag t " + where)
            .params(params)
            .query(Long.class)
            .single();
    }

    public List<TagView> countMemoriesPerTag() {
        String sql = "SELECT t.id, t.name AS nama, COUNT(it.image_id) AS jumlah_memori FROM Tag t JOIN Image_Tag it ON it.tag_id = t.id GROUP BY t.id, t.name ORDER BY jumlah_memori DESC, LOWER(t.name) ASC";
        return db.sql(sql)
            .query(TagView.class)
            .list();
    }

    // helper untuk cek ada tag yg udah dimasukin tp beda kapitalisasi atau tidak
    public boolean tagExist(String name) {
        return db.sql("SELECT EXISTS (SELECT 1 FROM Tag WHERE LOWER(name) = LOWER(:name))")
            .param("name", name)
            .query(Boolean.class)
            .single();
    }

    public Long addTag(String name) {
        return db.sql("INSERT INTO Tag (name) VALUES (:name) RETURNING id")
            .param("name", name)
            .query(Long.class)
            .single();
    }

    public int deleteById(Long id) {
        return db.sql("DELETE FROM Tag WHERE id = :id")
            .param("id", id)
            .update();
    }
}
