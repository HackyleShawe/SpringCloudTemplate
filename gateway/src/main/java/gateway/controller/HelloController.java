package gateway.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.cloud.context.config.annotation.RefreshScope;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RefreshScope
@RestController
public class HelloController {

    //测试从Nacos配置中心拉取配置项
    @Value("${test}")
    private String test;

    @GetMapping("/hi")
    public String hi() {
        return "hi " + test;
    }
}
