package com.my.diary.mydiary.controllers;

import com.my.diary.mydiary.models.DiaryPost;
import com.my.diary.mydiary.services.DiaryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@Slf4j
public class DiaryController {
    private final DiaryService diaryService;

    @Autowired
    public DiaryController(DiaryService diaryService) {
        this.diaryService = diaryService;
    }

    @GetMapping(value = "/diaries/{id}")
    public DiaryPost getDiaryPostById(@PathVariable("id") String id) {
        log.info("About to find diary {}", id);
        return this.diaryService.findDiaryPostById(id);
    }

    @GetMapping(value = "/diaries")
    public Page<DiaryPost> findDiaryPostsByAuthorId(
            @RequestParam(name = "authorId") String authorId,
            @RequestParam(name = "page", required = false, defaultValue = "0") Integer page,
            @RequestParam(name = "size", required = false, defaultValue = "50") Integer size,
            @RequestParam(name = "sort", required = false, defaultValue = "createTime") String label,
            @RequestParam(name = "desc", required = false, defaultValue = "true") boolean desc) {
        log.info("Page {}, Size {}", page, size);
        return this.diaryService.findDiaryPostsByAuthorId(authorId, PageRequest.of(page, size, Sort.by(Sort.Order.desc(label))));
    }
}
