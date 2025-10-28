package com.udacity.catpoint.image.service;

import java.awt.image.BufferedImage;

/**
 * Interface for image recognition service.
 * This interface allows for easy mocking and testing.
 */
public interface ImageService {
    /**
     * Analyzes an image to detect if it contains a cat.
     * @param image The image to analyze
     * @param confidenceThreshold Minimum confidence level (0.0 - 1.0)
     * @return true if a cat is detected with confidence above threshold
     */
    boolean imageContainsCat(BufferedImage image, float confidenceThreshold);
}