package com.womenshealth.service;

import java.util.List;

public interface ContentManager {

    void addContent(String title, String description);

    List<String> getAllContent();

    void deleteContent(String title);
}