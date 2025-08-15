package com.my.diary.mydiary.repository;

import com.my.diary.mydiary.models.Author;
import com.my.diary.mydiary.models.DiaryPost;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.repository.PagingAndSortingRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(collectionResourceRel = "author")
public interface AuthorRepository extends PagingAndSortingRepository<Author, String> {

    Page<DiaryPost> findDiaryPostsById(String authorId, Pageable pageable);

    DiaryPost findAuthorById(String id);

    Author save(Author author);

    void deleteById(String id);
}
