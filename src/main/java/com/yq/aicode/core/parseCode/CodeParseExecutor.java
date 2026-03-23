package com.yq.aicode.core.parseCode;

import com.yq.aicode.ai.enums.CodeGenTypeEnum;

public class CodeParseExecutor {

    public static final HtmlParseCode htmlParseCode = new HtmlParseCode();

    public static final MultiFileParseCode multiFileParseCode = new MultiFileParseCode();

    public static Object executorCodeParser(String code, CodeGenTypeEnum genTypeEnum) {
        switch (genTypeEnum) {
            case HTML:
                return htmlParseCode.parseCode(code);
            case MULTI_FILE:
                return multiFileParseCode.parseCode(code);
            default:
                throw new RuntimeException("不支持的代码生成模式");
        }
    }

}
