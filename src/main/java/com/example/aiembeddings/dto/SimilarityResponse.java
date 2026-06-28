package com.example.aiembeddings.dto;

public record SimilarityResponse(
        String text1,
        String text2,
        double similarity
) {
}
