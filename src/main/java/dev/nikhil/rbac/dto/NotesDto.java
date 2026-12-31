package dev.nikhil.rbac.dto;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class NotesDto {
    private Long id;
    private String title;
    private String description;
    private int pages;
}
