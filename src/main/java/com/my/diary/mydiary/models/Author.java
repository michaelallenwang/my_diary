package com.my.diary.mydiary.models;

import lombok.*;

import java.util.List;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Author extends AbstractModel{
    String username;
    String email;
    List<Author> followers;
    List<Author> subscribers;
//    List<DiaryPost> diaryPosts;
}
