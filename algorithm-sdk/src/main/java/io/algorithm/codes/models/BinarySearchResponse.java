package io.algorithm.codes.models;

import java.util.List;

public class BinarySearchResponse {
    private List<Integer> sortedArray;
    private int index;
    private List<BinarySearchStep> steps;

    public BinarySearchResponse(List<Integer> sortedArray, int index, List<BinarySearchStep> steps) {
        this.sortedArray = sortedArray;
        this.index = index;
        this.steps = steps;
    }

    public List<Integer> getSortedArray() {
        return sortedArray;
    }

    public void setSortedArray(List<Integer> sortedArray) {
        this.sortedArray = sortedArray;
    }

    public int getIndex() {
        return index;
    }

    public void setIndex(int index) {
        this.index = index;
    }

    public List<BinarySearchStep> getSteps() {
        return steps;
    }

    public void setSteps(List<BinarySearchStep> steps) {
        this.steps = steps;
    }
}
