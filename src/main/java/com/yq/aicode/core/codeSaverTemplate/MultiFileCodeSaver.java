package com.yq.aicode.core.codeSaverTemplate;

import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.ai.model.MultiFileCodeResult;
import com.yq.aicode.exception.BusinessException;
import com.yq.aicode.exception.ErrorCode;

public class MultiFileCodeSaver extends CoderSaverTemplate<MultiFileCodeResult> {
    @Override
    protected void validParam(MultiFileCodeResult result) {
        if (result == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR.getCode(), "请选择生成代码模式");
        }
    }

    @Override
    protected CodeGenTypeEnum getCodeGenType() {
        return CodeGenTypeEnum.MULTI_FILE;
    }

    @Override
    protected void saveFiles(MultiFileCodeResult result, String filePath) {
        writeFile(filePath, "index.html", result.getHtmlCode());
        writeFile(filePath, "index.css", result.getCssCode());
        writeFile(filePath, "index.js", result.getJsCode());
    }
}
