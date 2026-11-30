package org.example.natdiskbackend.pages.model;

import jakarta.persistence.*;
import org.example.natdiskbackend.model.Page;


@Entity
public class TextBlock {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private int id;
    private String text;
    @ManyToOne
   @JoinColumn("page_id")
    private Page page;

    public TextBlock() {
    }

    public TextBlock(String text, Page page) {
        this.text = text;
        this.page = page;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public Page getPage() {
        return page;
    }

    public void setPage(Page page) {
        this.page = page;
    }
}
