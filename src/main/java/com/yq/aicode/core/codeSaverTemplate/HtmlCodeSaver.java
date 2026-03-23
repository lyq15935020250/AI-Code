package com.yq.aicode.core.codeSaverTemplate;

import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.exception.BusinessException;
import com.yq.aicode.exception.ErrorCode;

public class HtmlCodeSaver extends CoderSaverTemplate<HtmlCodeResult> {
    @Override
    protected CodeGenTypeEnum getCodeGenType() {
        return CodeGenTypeEnum.HTML;
    }

    @Override
    protected void saveFiles(HtmlCodeResult result, String filePath) {
        writeFile(filePath, "index.html", result.getHtmlCode());
    }

    @Override
    protected void validParam(HtmlCodeResult result) {
        if (result == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR.getCode(), "请选择生成代码模式");
        }
    }

}
