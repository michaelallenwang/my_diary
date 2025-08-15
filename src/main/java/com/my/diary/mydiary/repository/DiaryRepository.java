package com.my.diary.mydiary.repository;

import com.my.diary.mydiary.models.Author;
import com.my.diary.mydiary.models.DiaryPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

import java.util.Date;

@RepositoryRestResource(collectionResourceRel = "diary")
public interface DiaryRepository extends PagingAndSortingRepository<DiaryPost, String> {

    Page<DiaryPost> findDiaryPostsByAuthorId(String authorId, Pageable pageable);

    DiaryPost findDiaryPostById(String id);

    DiaryPost save(DiaryPost diaryPost);

    void deleteById(String id);
//    CRUD
}
