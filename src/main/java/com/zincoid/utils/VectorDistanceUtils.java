package com.zincoid.utils;

public final class VectorDistanceUtils {

    private VectorDistanceUtils() {}

    public static float cosineSimilarity(float[] vectorA, float[] vectorB) {
        float dotProduct = 0.0f;
        float normA = 0.0f;
        float normB = 0.0f;
        for (int i = 0; i < vectorA.length; ++i) {
            dotProduct += vectorA[i] * vectorB[i];
            normA += vectorA[i] * vectorA[i];
            normB += vectorB[i] * vectorB[i];
        }
        return (float) (dotProduct / (Math.sqrt(normA) * Math.sqrt(normB)));
    }

    public static float euclideanDistance(float[] vectorA, float[] vectorB) {
        float distance = 0.0f;
        for (int i = 0; i < vectorA.length; ++i) {
            distance += (float) Math.pow(vectorA[i] - vectorB[i], 2);
        }
        return (float) Math.sqrt(distance);
    }
}
