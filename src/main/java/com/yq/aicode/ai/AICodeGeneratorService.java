package com.yq.aicode.ai;

import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.ai.model.MultiFileCodeResult;
import dev.langchain4j.service.SystemMessage;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

public interface AICodeGeneratorService {

    /**
     * 生成HTML代码
     *
     * @param userMessage
     * @return
     */
    @SystemMessage(fromResource = "prompt/html-prompt.txt")
    HtmlCodeResult generatorHtmlCode(String userMessage);

    /**
     * 生成多个文件代码
     *
     * @param userMessage
     * @return
     */
    @SystemMessage(fromResource = "prompt/multiFile-prompt.txt")
    MultiFileCodeResult generatorMultiFileCode(String userMessage);

    /**
     * 生成 HTML 代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码结果
     */
    @SystemMessage(fromResource = "prompt/codegen-html-system-prompt.txt")
    Flux<String> generateHtmlCodeStream(String userMessage);

    /**
     * 生成多文件代码（流式）
     *
     * @param userMessage 用户消息
     * @return 生成的代码结果
     */
    @SystemMessage(fromResource = "prompt/codegen-multi-file-system-prompt.txt")
    Flux<String> generateMultiFileCodeStream(String userMessage);


}
