package com.example.aiembeddings.dto;

import jakarta.validation.constraints.NotBlank;

public record EmbeddingRequest(
        @NotBlank(message = "text must not be blank")
        String text
) {
}
