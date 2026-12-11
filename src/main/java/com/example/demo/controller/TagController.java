package com.example.demo.controller;

import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.common.RequiredRole;
import com.example.demo.dto.PageResult;
import com.example.demo.dto.TagView;
import com.example.demo.service.TagService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import org.springframework.web.bind.annotation.PostMapping;



@Controller
@RequestMapping("/admin/tag")
@RequiredArgsConstructor
public class TagController {
    private final TagService tagService;

    @GetMapping
    @RequiredRole("ADMIN")
    public String showTags(@RequestParam(name = "keyword", required = false) String keyword, @RequestParam(name = "dir", defaultValue = "asc") String dir, @RequestParam(name = "page", defaultValue = "1") int page, Model model) {
        PageResult<TagView> tagPage = tagService.getTagPage(keyword, dir, page);
        List<TagView> tagStats = tagService.getStats();
        TagView tagTerbanyak = tagStats.isEmpty() ? null : tagStats.get(0);

        // dptin range tag x sampai y dari z di pagination
        long awalData = tagPage.totalItems() == 0 ? 0 : (long) (tagPage.page() - 1) * tagPage.size() + 1;
        long akhirData = tagPage.totalItems() == 0 ? 0 : Math.min((long) tagPage.page() * tagPage.size(), tagPage.totalItems());

        model.addAttribute("daftarTag", tagPage.items());
        model.addAttribute("tagTerpopuler", tagStats);
        model.addAttribute("tagTeratas", tagTerbanyak);
        model.addAttribute("totalTag", tagService.countAllTags()); // total semua tag
        model.addAttribute("totalTagFiltered", tagPage.totalItems()); // total untuk di halaman itu
        model.addAttribute("awalData", awalData);
        model.addAttribute("akhirData", akhirData);
        model.addAttribute("halamanSaatIni", tagPage.page());
        model.addAttribute("totalHalaman", tagPage.totalPages());
        model.addAttribute("keyword", keyword != null ? keyword.trim() : "");
        model.addAttribute("dir", "desc".equalsIgnoreCase(dir) ? "desc" : "asc");

        return "admin/ManajemenTag";
    }
    
    @PostMapping()
    @RequiredRole("ADMIN")
    public String createTag(@RequestParam(name = "nama", required = false) String nama, RedirectAttributes attributes) {
        try {
            tagService.createTag(nama);
            attributes.addFlashAttribute("success", "Tag berhasil ditambahkan");
        } catch (IllegalArgumentException e) {
            attributes.addFlashAttribute("addError", e.getMessage());
            attributes.addFlashAttribute("oldTagName", nama); // biar klo error input tagnya ga lgsg ilang
        }

        return "redirect:/admin/tag";
    }
    
    @PostMapping("/{id}/delete")
    @RequiredRole("ADMIN")
    public String deleteTag(@PathVariable("id") Long id, RedirectAttributes attributes) {
        try {
            tagService.deleteTag(id);
            attributes.addFlashAttribute("success", "Tag berhasil dihapus");
        } catch (IllegalArgumentException e) {
            attributes.addFlashAttribute("error", e.getMessage());
        }

        return "redirect:/admin/tag";
    }
}
