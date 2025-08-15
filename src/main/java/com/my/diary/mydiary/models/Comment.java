package com.my.diary.mydiary.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class Comment extends Post{
    List<Comment> replies;
}
