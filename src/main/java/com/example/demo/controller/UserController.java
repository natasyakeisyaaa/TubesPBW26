package com.example.demo.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import com.example.demo.common.RequiredRole;
import com.example.demo.dto.PageResult;
import com.example.demo.dto.UserView;
import com.example.demo.service.TagService;
import com.example.demo.service.UserService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
@RequestMapping("/admin/pengguna")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final TagService tagService;

    @GetMapping
    @RequiredRole("ADMIN")
    public String showUsers(@RequestParam(name = "keyword", required = false) String keyword, @RequestParam(name = "sortBy", defaultValue = "username") String sortBy, @RequestParam(name = "dir", defaultValue = "asc") String dir, @RequestParam(name = "page", defaultValue = "1") int page, Model model) {
        PageResult<UserView> userPage = userService.getUserPage(keyword, sortBy, dir, page);

        model.addAttribute("totalPengguna", userService.countAllUsers());
        model.addAttribute("totalMemori", userService.countAllImages());
        model.addAttribute("totalTag", tagService.countAllTags());
        model.addAttribute("daftarPengguna", userPage.items());
        model.addAttribute("totalPenggunaFiltered", userPage.totalItems());
        model.addAttribute("halamanSaatIni", userPage.page());
        model.addAttribute("totalHalaman", userPage.totalPages());
        model.addAttribute("keyword", keyword != null ? keyword.trim() : "");
        model.addAttribute("sortBy", "fullName".equalsIgnoreCase(sortBy) ? "fullName" : "username");
        model.addAttribute("dir", "desc".equalsIgnoreCase(dir) ? "desc" : "asc");

        return "admin/ManajemenPengguna";
    }

    @PostMapping("/{id}/delete")
    @RequiredRole("ADMIN")
    public String postMethodName(@PathVariable("id") Long id, RedirectAttributes attributes) {
        try {
            userService.deleteUser(id);
            attributes.addFlashAttribute("success", "User dan semua memorinya berhasil dihapus");
        } catch (IllegalArgumentException | IllegalStateException e) {
            attributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/pengguna";
    }
    
}
