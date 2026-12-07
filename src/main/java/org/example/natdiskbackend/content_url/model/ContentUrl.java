package org.example.natdiskbackend.content_url.model;

import jakarta.persistence.*;
import org.example.natdiskbackend.events.model.Event;
import org.example.natdiskbackend.pages.model.Page;

@Entity
public class ContentUrl {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(length = 255)
    private String title;

    @Column(length = 1000)
    private String contentUrl;

    @ManyToOne
    @JoinColumn(name = "page_id")
    private Page page;

    @ManyToOne
    @JoinColumn(name = "event_id")
    private Event event;

    public ContentUrl(){}

    public ContentUrl(String title, String contentUrl, Page page, Event event) {
        this.title = title;
        this.contentUrl = contentUrl;
        this.page = page;
        this.event = event;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getContentUrl() {
        return contentUrl;
    }

    public void setContentUrl(String contentUrl) {
        this.contentUrl = contentUrl;
    }

    public Page getPage() {
        return page;
    }

    public void setPage(Page page) {
        this.page = page;
    }

    public Event getEvent() {
        return event;
    }

    public void setEvent(Event event) {
        this.event = event;
    }
}
