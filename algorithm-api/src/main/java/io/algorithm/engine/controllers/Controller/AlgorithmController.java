package io.algorithm.engine.controllers.Controller;

import io.algorithm.codes.models.BinarySearchRequest;
import io.algorithm.codes.models.BinarySearchResponse;
import io.algorithm.codes.models.MedianRequest;
import io.algorithm.engine.controllers.service.AlgorithmService;
import io.micronaut.http.annotation.Body;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Post;

import java.util.List;
import java.util.Map;


@Controller("/algorithm")
public class AlgorithmController {

    public final AlgorithmService algorithmService;

    public AlgorithmController(AlgorithmService algorithmService){
        this.algorithmService = algorithmService;
    }

    @Post("/add-two-numbers")
    public int addTwoNumbers(@Body Map<String, Integer> body) {
        return body.get("a") + body.get("b");
    }

    @Post("/median-of-two-sorted-arrays")
    public double findMedianofSortedArrays(MedianRequest request){
        return algorithmService.findMedianSortedArrays(request.getNums1(),request.getNums2());
    }

    @Post("/binarySearch")
    public BinarySearchResponse findTargetElementThroughBinarySearch(@Body BinarySearchRequest request){
        return algorithmService.findTargetElementThroughBinarySearch(request.getArray(), request.getTarget());
    }
}
