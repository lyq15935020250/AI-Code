package com.yq.aicode.ai;

import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.ai.model.MultiFileCodeResult;
import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class AICodeGeneratorServiceTest {

    @Resource
    private AICodeGeneratorService aiCodeGeneratorService;

    @Test
    void generatorHtmlCode() {
        HtmlCodeResult s = aiCodeGeneratorService.generatorHtmlCode("生成一个html页面 20行");
        System.out.println(s);
    }

    @Test
    void generatorMultiFileCode() {
        MultiFileCodeResult s = aiCodeGeneratorService.generatorMultiFileCode("生成一个html页面 20行");
        System.out.println(s);
    }
}