package org.zerock.service;

import org.zerock.domain.DailyReviewPage;

public interface DailyReviewService {
    DailyReviewPage getPage(int requestedPage, String mealTime);
    void register(Integer score, String text, String mealTime);
    void modify(Long reviewId, Integer score, String text);
    void remove(Long reviewId);
}
