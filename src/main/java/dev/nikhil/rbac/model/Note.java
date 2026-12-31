package dev.nikhil.rbac.model;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Entity
@Setter
@Getter
public class Note extends BaseModal{
    private String title;
    private String description;
    private int pages;
}
