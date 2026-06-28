package com.example.aiembeddings.dto;

import java.util.List;

public record EmbeddingResponse(
        String text,
        int dimensions,
        List<Double> embeddingPreview
) {
}
