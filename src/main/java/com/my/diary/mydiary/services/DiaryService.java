package com.my.diary.mydiary.services;

import com.my.diary.mydiary.models.Author;
import com.my.diary.mydiary.models.DiaryPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;

public interface DiaryService {
    Page<DiaryPost> findDiaryPostsByAuthorId(String authorId, PageRequest pageRequest);

    DiaryPost findDiaryPostById(String id);

    DiaryPost save(DiaryPost diaryPost);

    void deleteById(String id);
}
