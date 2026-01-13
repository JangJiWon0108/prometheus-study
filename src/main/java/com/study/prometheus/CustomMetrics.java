package com.study.prometheus;

import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.stereotype.Component;
import io.micrometer.core.instrument.Counter;

@Component
public class CustomMetrics {

    private final Counter customCounter;

    public CustomMetrics(MeterRegistry meterRegistry) {
        // MeterRegistry에서 "custom_metric"라는 이름의 counter를 생성
        // "type"과 "example"은 라벨(Label)을 추가하여 메트릭을 구분할 수 있도록 설정
        customCounter = meterRegistry.counter("custom_metric", "type", "example");
    }

    public void incrementCounter() {
        customCounter.increment();  // 카운터 1 증가
    }

}