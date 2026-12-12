package com.example.demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.dto.PageResult;
import com.example.demo.dto.UserView;
import com.example.demo.repository.ImageRepository;
import com.example.demo.repository.UserRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class UserService {
    private static final int PAGE_SIZE = 10;

    private final UserRepository userRepository;
    private final ImageRepository imageRepository;
    private final FileStorageService fileStorageService;

    /**
     * Method untuk render list user sesuai filter dan page
     * @param keyword
     * @param sortBy
     * @param dir
     * @param page
     * @return PageResult berisi userview
     */
    public PageResult<UserView> getUserPage(String keyword, String sortBy, String dir, int page) {
        long totalItems = userRepository.countUsers(keyword);
        int totalPages = Math.max(1, (int) Math.ceil((double) totalItems / PAGE_SIZE));
        int safePage = Math.max(1, Math.min(totalPages, page));

        if (totalItems == 0) {
            return new PageResult<>(List.of(), safePage, PAGE_SIZE, 0L, totalPages);
        }

        int offset = (safePage - 1) * PAGE_SIZE;
        List<UserView> users = userRepository.findUsers(keyword, sortBy, dir, PAGE_SIZE, offset);
        return new PageResult<>(users, safePage, PAGE_SIZE, totalItems, totalPages);
    }

    /**
     * Method untuk menghitung jumlah user terdaftar
     * @return jumlah user
     */
    public long countAllUsers() {
        return userRepository.countUsers(null);
    }

    /**
     * Method untuk menghitung jumlah gambar
     * @return jumlah gambar
     */
    public long countAllImages() {
        return imageRepository.countGallery(null, null, null);
    }

    /**
     * Method transaksional untuk menghapus user. User akan dihapus dari database terlebih dahulu, lalu semua foto di folder uploads akan dihapus 1 per 1 juga
     * @param id
     */
    @Transactional
    public void deleteUser(Long id) {
        if (id == null) throw new IllegalArgumentException("ID User tidak valid");

        List<String> imagePaths = imageRepository.findImagePathsByUserId(id);
        int deleted = userRepository.deleteById(id);

        if (deleted == 0) throw new IllegalArgumentException("Gagal menghapus user / User tidak ditemukan");
        
        // apus semua image yg tersimpan di folder uploads yg diupload user
        for (String path : imagePaths) {
            fileStorageService.delete(path);
        }
    }
}
