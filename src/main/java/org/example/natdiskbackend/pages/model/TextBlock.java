package org.example.natdiskbackend.pages.model;

import jakarta.persistence.*;
import org.example.natdiskbackend.pages.model.Page;


@Entity
public class TextBlock {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @Column(length = 5000)
    private String text;
    private String title;
    private int sortOrder;
    @ManyToOne
    @JoinColumn(name = "page_id")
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

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getSortOrder() {
        return sortOrder;
    }

    public void setSortOrder(int sortOrder) {
        this.sortOrder = sortOrder;
    }
}
