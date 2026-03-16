package com.scrypto.backend.project.dto;

import com.scrypto.backend.project.entity.ProjectItem;
import com.scrypto.backend.project.enums.Category;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class ProjectRequestDto {
    private Category category;
    private String title;
    private String year;
    private String period;
    private String target;
    private String description;
    private String techStack;
    private String imageUrl;
    private Integer sequence;

    public ProjectItem toEntity() {
        return ProjectItem.builder()
                .category(category)
                .title(title)
                .year(year)
                .period(period)
                .target(target)
                .description(description)
                .techStack(techStack)
                .imageUrl(imageUrl)
                .sequence(sequence)
                .build();
    }
}