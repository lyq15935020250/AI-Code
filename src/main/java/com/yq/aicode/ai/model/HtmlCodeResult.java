package com.yq.aicode.ai.model;

import dev.langchain4j.model.output.structured.Description;
import lombok.Data;

@Data
@Description("HTML代码结果")
public class HtmlCodeResult {

    @Description("HTML代码")
    private String htmlCode;

    @Description("描述")
    private String description;
}
