package io.algorithm.codes.models;

import java.util.List;

public class BinarySearchRequest {

    private List<Integer> array;
    private int target;

    public List<Integer> getArray() {
        return array;
    }

    public void setArray(List<Integer> array) {
        this.array = array;
    }

    public int getTarget() {
        return target;
    }

    public void setTarget(int target) {
        this.target = target;
    }
}
