package io.algorithm.codes.models;

public class BinarySearchStep {

    private int left;
    private int right;
    private int mid;
    private String status;

    public BinarySearchStep(int left, int right, int mid, String status) {
        this.left = left;
        this.right = right;
        this.mid = mid;
        this.status = status;
    }

    public int getLeft() {
        return left;
    }

    public void setLeft(int left) {
        this.left = left;
    }

    public int getRight() {
        return right;
    }

    public void setRight(int right) {
        this.right = right;
    }

    public int getMid() {
        return mid;
    }

    public void setMid(int mid) {
        this.mid = mid;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
