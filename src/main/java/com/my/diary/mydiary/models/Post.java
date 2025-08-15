package com.my.diary.mydiary.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Post extends AbstractModel{
    String authorId;
    String content;
    int likes;
    int dislikes;
    Date createdTime;
}
