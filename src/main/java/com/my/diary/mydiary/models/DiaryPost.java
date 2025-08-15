package com.my.diary.mydiary.models;

import lombok.*;
import lombok.experimental.SuperBuilder;

import java.util.List;


@Data
@EqualsAndHashCode(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@SuperBuilder
public class DiaryPost extends Post {
    String title;
    List<String> comments;
}
