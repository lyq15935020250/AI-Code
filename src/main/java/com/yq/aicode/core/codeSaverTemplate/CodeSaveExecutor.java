package com.yq.aicode.core.codeSaverTemplate;

import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.ai.model.MultiFileCodeResult;

import java.io.File;

public class CodeSaveExecutor {

    public static final HtmlCodeSaver htmlCodeSaver = new HtmlCodeSaver();

    public static final MultiFileCodeSaver multiFileCodeSaver = new MultiFileCodeSaver();

    public static File executorCodeSave(Object resultCode, CodeGenTypeEnum genTypeEnum, Long appId) {
        switch (genTypeEnum) {
            case HTML:
                return htmlCodeSaver.saveCode((HtmlCodeResult) resultCode, appId);
            case MULTI_FILE:
                return multiFileCodeSaver.saveCode((MultiFileCodeResult) resultCode, appId);
            default:
                throw new RuntimeException("不支持的代码生成模式");
        }
    }

}
