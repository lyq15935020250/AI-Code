package com.yq.aicode.core;

import cn.hutool.core.io.FileUtil;
import cn.hutool.core.util.IdUtil;
import cn.hutool.core.util.StrUtil;
import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.ai.model.MultiFileCodeResult;
import com.yq.aicode.constant.AppConstant;
import org.springframework.stereotype.Service;

import java.io.File;
import java.nio.charset.StandardCharsets;

@Service
public class CodeFileSaver {

    /**
     * 存放生成代码文件的根目录
     */
    private static final String CODE_FILE_PATH = AppConstant.CODE_OUTPUT_ROOT_DIR;

    /**
     * 保存HTML代码文件
     *
     * @param result
     */
    public File htmlFileSave(HtmlCodeResult result) {
        String dirPath = getFilePath(CodeGenTypeEnum.HTML.getValue());
        writeFile(dirPath, "index.html", result.getHtmlCode());
        return new File(dirPath);
    }

    /**
     * 保存多个文件代码文件
     *
     * @param result
     */
    public File multiFileSave(MultiFileCodeResult result) {
        String dirPath = getFilePath(CodeGenTypeEnum.MULTI_FILE.getValue());
        writeFile(dirPath, "index.html", result.getHtmlCode());
        writeFile(dirPath, "index.css", result.getCssCode());
        writeFile(dirPath, "index.js", result.getJsCode());
        return new File(dirPath);
    }

    /**
     * 获取文件保存路径
     *
     * @return
     */
    private String getFilePath(String bizType) {
        String basePath = StrUtil.format("{}_{}", bizType, IdUtil.getSnowflakeNextIdStr());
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
    private void writeFile(String dirPath, String fileName, String content) {
        String filePath = dirPath + File.separator + fileName;
        FileUtil.writeString(content, filePath, StandardCharsets.UTF_8);
    }


}
