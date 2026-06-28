package com.example.aiembeddings.service;

import com.example.aiembeddings.dto.EmbeddingResponse;
import com.example.aiembeddings.dto.SimilarityResponse;
import org.apache.commons.math3.linear.ArrayRealVector;
import org.apache.commons.math3.linear.RealVector;
import org.springframework.ai.embedding.EmbeddingModel;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class EmbeddingServiceImpl implements EmbeddingService {

    private static final int PREVIEW_SIZE = 10;

    private final EmbeddingModel embeddingModel;

    public EmbeddingServiceImpl(EmbeddingModel embeddingModel) {
        this.embeddingModel = embeddingModel;
    }

    @Override
    public EmbeddingResponse generateEmbedding(String text) {
        float[] embedding = embeddingModel.embed(text);

        return new EmbeddingResponse(
                text,
                embedding.length,
                firstValues(embedding)
        );
    }

    @Override
    public SimilarityResponse calculateSimilarity(String text1, String text2) {
        float[] firstEmbedding = embeddingModel.embed(text1);
        float[] secondEmbedding = embeddingModel.embed(text2);

        double similarity = cosineSimilarity(firstEmbedding, secondEmbedding);

        return new SimilarityResponse(
                text1,
                text2,
                round(similarity, 4)
        );
    }

    private static List<Double> firstValues(float[] embedding) {
        int previewLength = Math.min(PREVIEW_SIZE, embedding.length);
        List<Double> preview = new ArrayList<>(previewLength);

        for (int i = 0; i < previewLength; i++) {
            preview.add(round(embedding[i], 6));
        }

        return preview;
    }

    private static double cosineSimilarity(float[] first, float[] second) {
        if (first.length != second.length) {
            throw new IllegalArgumentException("Embedding vectors must have the same number of dimensions.");
        }

        RealVector firstVector = new ArrayRealVector(toDoubleArray(first));
        RealVector secondVector = new ArrayRealVector(toDoubleArray(second));

        /*
         * Why cosine similarity?
         * Cosine similarity measures the angle between two vectors. For embeddings,
         * direction usually matters more than raw vector length, so cosine similarity
         * is a simple and common way to estimate whether two texts mean similar things.
         */
        if (firstVector.getNorm() == 0.0 || secondVector.getNorm() == 0.0) {
            return 0.0;
        }

        return firstVector.cosine(secondVector);
    }

    private static double[] toDoubleArray(float[] values) {
        double[] result = new double[values.length];

        for (int i = 0; i < values.length; i++) {
            result[i] = values[i];
        }

        return result;
    }

    private static double round(double value, int decimalPlaces) {
        double scale = Math.pow(10, decimalPlaces);
        return Math.round(value * scale) / scale;
    }
}
