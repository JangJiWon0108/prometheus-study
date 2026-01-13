package com.study.prometheus;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class MetricsController {

    @Autowired
    private CustomMetrics customMetrics;

    // 해당 경로에서 메서드 호출 : 커스텀 메트릭 카운터 1 증가
    @GetMapping("/increment")
    public String incrementMetric() {
        customMetrics.incrementCounter();
        return "Custom metric incremented!";
    }

}