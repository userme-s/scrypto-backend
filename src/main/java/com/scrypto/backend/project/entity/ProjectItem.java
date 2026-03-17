package com.scrypto.backend.project.entity;

import com.scrypto.backend.project.enums.Category;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter @Setter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
@AllArgsConstructor
@Builder
public class ProjectItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Enumerated(EnumType.STRING)
    private Category category;

    private String title;
    private String year;
    private String period;
    private String target;

    @Column(columnDefinition = "TEXT")
    private String description;

    private String techStack; // 이제 단순 문자열로 저장합니다 (예: "React, Spring, AWS")
    private String imageUrl;
    private Integer sequence;

    public void update(Category category, String title, String year, String period,
                       String target, String description, String techStack, String imageUrl) {
        this.category = category;
        this.title = title;
        this.year = year;
        this.period = period;
        this.target = target;
        this.description = description;
        this.techStack = techStack;
        this.imageUrl = imageUrl;
    }
}