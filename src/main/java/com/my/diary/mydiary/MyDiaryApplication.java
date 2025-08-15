package com.my.diary.mydiary;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.my.diary.mydiary.models.Author;
import com.my.diary.mydiary.models.DiaryPost;
import com.my.diary.mydiary.repository.AuthorRepository;
import com.my.diary.mydiary.repository.DiaryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;

import java.lang.reflect.Type;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@SpringBootApplication
public class MyDiaryApplication implements CommandLineRunner {

    @Value("${upload.test.data}")
    private boolean upLoadData;

    @Autowired
    private DiaryRepository repository;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private ResourceLoader resourceLoader;

    public static void main(String[] args) {
        SpringApplication.run(MyDiaryApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        if (upLoadData) {
            Gson gson = new Gson();
            Resource resource = resourceLoader.getResource("classpath:" + "diary-post-test.json");
            String content = Files.readString(resource.getFile().toPath());
            Type listType = new TypeToken<ArrayList<DiaryPost>>() {}.getType();
            List<DiaryPost> list = gson.fromJson(content, listType);
            System.out.println("Read Data finished");
            Date date = new Date();
            for (DiaryPost e : list) {
                e.setCreatedTime(date);
                repository.save(e);
            }

            resource = resourceLoader.getResource("classpath:" + "author-test.json");
            String content1 = Files.readString(resource.getFile().toPath());
            Type listType1 = new TypeToken<ArrayList<Author>>() {}.getType();
            List<Author> list1 = gson.fromJson(content1, listType1);
            System.out.println("Read Data finished");
            for (Author e : list1) {
                authorRepository.save(e);
            }
        }
    }
}
