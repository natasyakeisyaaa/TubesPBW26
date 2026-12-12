package com.example.demo.service;

import java.util.List;

import org.springframework.dao.DuplicateKeyException;
import org.springframework.stereotype.Service;

import com.example.demo.dto.PageResult;
import com.example.demo.dto.TagView;
import com.example.demo.repository.TagRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class TagService {
    private static final int PAGE_SIZE = 10; // jumlah tag yg ditampilkan per halaman
    private static final int MAX_TINGGI_BAR = 120;
    private static final int MIN_TINGGI_BAR = 16;

    private final TagRepository tagRepository;

    /**
     * Method untuk merender semua tag sesuai filter dalam page tertentu
     * @param keyword
     * @param dir
     * @param page
     * @return PageResult berisi tag
     */
    public PageResult<TagView> getTagPage(String keyword, String dir, int page) {
        long totalItems = tagRepository.countTags(keyword);
        int totalPages = Math.max(1, (int) Math.ceil((double) totalItems / PAGE_SIZE));
        int safePage = Math.max(1, Math.min(totalPages, page));

        if (totalItems == 0) return new PageResult<>(List.of(), safePage, PAGE_SIZE, 0L, totalPages);
        int offset = (safePage - 1) * PAGE_SIZE;
        
        List<TagView> tags = tagRepository.findTags(keyword, dir, PAGE_SIZE, offset);
        return new PageResult<>(tags, safePage, PAGE_SIZE, totalItems, totalPages);
    }

    /**
     * Method untuk mendapatkan statistik tag untuk semua tag yang sudah pernah digunakan untuk memori. tinggi bar didefinisikan disini menggunakan proporsi terhadap tag dengan memori terbanyak
     * @return list of TagView
     */
    public List<TagView> getStats() {
        List<TagView> usedTags = tagRepository.countMemoriesPerTag();

        if (usedTags.isEmpty()) return usedTags; // 0 memori
        long maxMemori = usedTags.get(0).getJumlahMemori();

        for (TagView tag : usedTags) {
            int height = (int) Math.round((double) tag.getJumlahMemori() / maxMemori * MAX_TINGGI_BAR); // proporsi sesuai tag dengan memori terbanyak
            tag.setTinggiBar(Math.max(MIN_TINGGI_BAR, height));
        }

        return usedTags;
    }

    /**
     * Method untuk menghitung semua jumlah tag yg terdaftar
     * @return jumlah tag
     */
    public long countAllTags() {
        return tagRepository.countTags(null);
    }

    /**
     * Method untuk mendaftarkan nama tag baru yang harus unik
     * @param nama
     * @return id tag yang baru
     */
    public long createTag(String nama) {
        if (nama == null || nama.isBlank()) throw new IllegalArgumentException("Nama tag wajib diisi");

        String normalized = nama.trim().replaceAll("\\s+", " ").toLowerCase(); // apus spasi berlebih dan semuanya jadi lowercase
        if (normalized.contains("#")) throw new IllegalArgumentException("Nama tag tidak boleh mengandung simbol #");
        if (normalized.length() < 3 || normalized.length() > 20) throw new IllegalArgumentException("Nama tag harus 3-20 karakter panjangnya");
        if (tagRepository.tagExist(normalized)) throw new IllegalArgumentException("Nama tag sudah ada");

        try {
            return tagRepository.addTag(normalized);
        } catch (DuplicateKeyException e) { // jaga jaga race condition klo ad lbh dari 1 device yg lagi masukin tag bersamaan 
            throw new IllegalArgumentException("Error membuat tag, coba lagi");
        }
    }

    /**
     * Method untuk menghapus tag yang terdaftar. Otomatis unbind semua foto foto yang menggunakan tag ini
     * @param id
     */
    public void deleteTag(Long id) {
        if (id == null) throw new IllegalArgumentException("ID Tag tidak valid");
        int deleted = tagRepository.deleteById(id);

        if (deleted == 0) throw new IllegalArgumentException("Tag tidak ditemukan / Gagal menghapus tag");
    }
}
