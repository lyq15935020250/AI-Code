package com.yq.aicode.core.codeSaverTemplate;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.constant.AppConstant;
import com.yq.aicode.exception.BusinessException;
import com.yq.aicode.exception.ErrorCode;

import java.io.File;
import java.nio.charset.StandardCharsets;

public abstract class CoderSaverTemplate<T> {

    /**
     * 存放生成代码文件的根目录
     */
    private static final String CODE_FILE_PATH = AppConstant.CODE_OUTPUT_ROOT_DIR;

    public final File saveCode(T result,Long appId) {

        // 校验参数
        validParam(result);
        // 构建目录
        String filePath = getFilePath(appId);
        // 保存文件
        saveFiles(result, filePath);
        // 返回文件
        return new File(filePath);
    }

    protected abstract void validParam(T result);

    /**
     * 获取文件保存路径
     *
     * @return
     */
    private String getFilePath(Long appId) {
        String bizType = getCodeGenType().getValue();
        String basePath = StrUtil.format("{}_{}", bizType, appId);
        String dirPath = CODE_FILE_PATH + File.separator + basePath;
        FileUtil.mkdir(dirPath);
        return dirPath;
    }

    /**
     * 写入单个文件
     *
     * @param dirPath
     * @param fileName
     * @param content
     */
    protected void writeFile(String dirPath, String fileName, String content) {
        String filePath = dirPath + File.separator + fileName;
        FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
    }

    protected abstract CodeGenTypeEnum getCodeGenType();

    protected abstract void saveFiles(T result, String filePath);

}
