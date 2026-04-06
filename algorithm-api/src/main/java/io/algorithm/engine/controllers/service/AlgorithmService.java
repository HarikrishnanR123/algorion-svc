package io.algorithm.engine.controllers.service;

import io.algorithm.codes.models.BinarySearchResponse;
import io.algorithm.codes.models.BinarySearchStep;
import jakarta.inject.Inject;
import jakarta.inject.Singleton;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Singleton
public class AlgorithmService {

    @Inject
    ESP32Service esp32Service;


    public AlgorithmService() {

    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        if (nums1.length > nums2.length) {
            return findMedianSortedArrays(nums2,nums1);
        }

        int m = nums1.length;
        int n = nums2.length;

        int low = 0, high = m;

        while (low <= high) {
            int partitionX = (low + high) / 2;
            int partitionY = (m + n + 1) / 2 - partitionX;

            int maxLeftX = (partitionX == 0) ? Integer.MIN_VALUE : nums1
                    [partitionX - 1];
            int minRightX = (partitionX == m) ? Integer.MAX_VALUE : nums1
                    [partitionX];

            int maxLeftY = (partitionY == 0) ? Integer.MIN_VALUE : nums2
                    [partitionY - 1];
            int minRightY = (partitionY == n) ? Integer.MAX_VALUE : nums2
                    [partitionY];

            if (maxLeftX <= minRightY && maxLeftY <= minRightX) {

                if ((m + n) % 2 == 0) {
                    return (Math.max(maxLeftX, maxLeftY) +
                            Math.min(minRightX, minRightY)) / 2.0;
                } else {
                    return Math.max(maxLeftX, maxLeftY);
                }

            } else if (maxLeftX > minRightY) {
                high = partitionX - 1;
            } else {
                low = partitionX + 1;
            }
        }

        throw new IllegalArgumentException("Input arrays are not sorted");

    }

    public BinarySearchResponse findTargetElementThroughBinarySearch(List<Integer> nums, int target) {

        Collections.sort(nums);

        int left = 0;
        int right = nums.size() - 1;
        int index = -1;

        List<BinarySearchStep> steps = new ArrayList<>();

        while (left <= right) {

            int mid = left + (right - left) / 2;
            esp32Service.sendIndex(mid,target);

            steps.add(new BinarySearchStep(left, right, mid, "checking"));

            if (nums.get(mid) == target) {
                index = mid;
                steps.add(new BinarySearchStep(left, right, mid, "found"));
                break;
            } else if (nums.get(mid) < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        if (index == -1) {
            steps.add(new BinarySearchStep(left, right, -1, "not_found"));
        }

        return new BinarySearchResponse(nums, index, steps);
    }

}
