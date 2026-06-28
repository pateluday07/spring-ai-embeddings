package com.example.aiembeddings.dto;

import jakarta.validation.constraints.NotBlank;

public record SimilarityRequest(
        @NotBlank(message = "text1 must not be blank")
        String text1,

        @NotBlank(message = "text2 must not be blank")
        String text2
) {
}
