package com.practice.productcatalogservice.dto;

import java.util.List;

public record GeminiEmbeddingResponse(List<Embedding> embeddings) {
    public record Embedding(List<Float> values) {
    }
}
