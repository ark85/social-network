package io.github.ark85.study.socialnetwork.client;

import io.github.ark85.study.socialnetwork.model.api.response.CounterGetResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

@FeignClient(name = "counter-client", url = "${social-network.counters.url}")
public interface CounterClient {

    @GetMapping("/counter/{counterName}")
    CounterGetResponse getCounterCount(
            @PathVariable String counterName,
            @RequestHeader("Authorization") String authorization);
}
