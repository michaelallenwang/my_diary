package com.my.diary.mydiary.services.impl;

import com.my.diary.mydiary.models.Author;
import com.my.diary.mydiary.models.DiaryPost;
import com.my.diary.mydiary.repository.AuthorRepository;
import com.my.diary.mydiary.repository.DiaryRepository;
import com.my.diary.mydiary.services.DiaryService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@Slf4j
public class DiaryServiceImpl implements DiaryService {
    private final DiaryRepository diaryRepository;
    private final AuthorRepository authorRepository;

    @Autowired
    public DiaryServiceImpl(DiaryRepository diaryRepository, AuthorRepository authorRepository){
        this.diaryRepository = diaryRepository;
        this.authorRepository = authorRepository;
    }


    @Override
    public Page<DiaryPost> findDiaryPostsByAuthorId(String authorId, PageRequest pageRequest) {
        log.info("About to fetch diaries with authorId {}", authorId);
        return this.diaryRepository.findDiaryPostsByAuthorId(authorId, pageRequest);
    }


    @Override
    public DiaryPost findDiaryPostById(String id) {
        log.info("About to fetch diary with id {}", id);
        return this.diaryRepository.findDiaryPostById(id);
    }

    @Override
    public DiaryPost save(DiaryPost diaryPost) {
        log.info("About to save diary {}", diaryPost);
        return this.diaryRepository.save(diaryPost);
    }

    @Override
    public void deleteById(String id) {
        log.info("About to delete diary {}", id);
        this.diaryRepository.deleteById(id);
    }
}
