package org.example.natdiskbackend.pages.service;

import org.example.natdiskbackend.pages.model.Page;
import org.example.natdiskbackend.pages.repository.PageRepository;

public class PageService {
    private PageRepository pageRepository;

    public PageService(PageRepository pageRepository) {
        this.pageRepository = pageRepository;
    }
    public Page createPage(Page page){
        return pageRepository.save(page);
    }
}
