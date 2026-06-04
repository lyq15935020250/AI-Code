package com.yq.aicode.core;

import com.yq.aicode.ai.AICodeGeneratorService;
import com.yq.aicode.ai.AICodeGeneratorServiceFactory;
import com.yq.aicode.ai.enums.CodeGenTypeEnum;
import com.yq.aicode.ai.model.HtmlCodeResult;
import com.yq.aicode.ai.model.MultiFileCodeResult;
import com.yq.aicode.core.codeSaverTemplate.CodeSaveExecutor;
import com.yq.aicode.core.codeSaverTemplate.CoderSaverTemplate;
import com.yq.aicode.core.parseCode.CodeParseExecutor;
import com.yq.aicode.exception.BusinessException;
import com.yq.aicode.exception.ErrorCode;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Flux;

import java.io.File;

@Slf4j
@Service
public class CodeGeneratorServiceFacade {

    @Autowired
    private CodeFileSaver codeFileSaver;

    @Autowired
    private AICodeGeneratorServiceFactory aiCodeGeneratorServiceFactory;

    public File generateAndSaveCode(String userMessage, CodeGenTypeEnum codeGenTypeEnum, Long appId) {
        if (codeGenTypeEnum == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR, "生成类型为空");
        }
        AICodeGeneratorService aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAICodeServiceByCache(appId);
        return switch (codeGenTypeEnum) {
            case HTML -> {
                HtmlCodeResult result = aiCodeGeneratorService.generatorHtmlCode(userMessage);
                yield CodeSaveExecutor.executorCodeSave(result, CodeGenTypeEnum.HTML, appId);
            }
            case MULTI_FILE -> {
                MultiFileCodeResult result = aiCodeGeneratorService.generatorMultiFileCode(userMessage);
                yield CodeSaveExecutor.executorCodeSave(result, CodeGenTypeEnum.MULTI_FILE, appId);
            }
            default -> {
                String errorMessage = "不支持的生成类型：" + codeGenTypeEnum.getValue();
                throw new BusinessException(ErrorCode.SYSTEM_ERROR, errorMessage);
            }
        };
    }

    public Flux<String> generateCodeStream(String userMessage, CodeGenTypeEnum codeGenType, Long appId) {

        if (codeGenType == null) {
            throw new BusinessException(ErrorCode.SYSTEM_ERROR.getCode(), "请选择生成代码模式");
        }
        AICodeGeneratorService aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAICodeServiceByCache(appId);
        return switch (codeGenType) {
            case HTML -> {
                Flux<String> stringFlux = aiCodeGeneratorService.generateHtmlCodeStream(userMessage);
                yield processCodeStream(stringFlux, codeGenType, appId);
            }
            case MULTI_FILE -> {
                Flux<String> stringFlux = aiCodeGeneratorService.generateMultiFileCodeStream(userMessage);
                yield processCodeStream(stringFlux, codeGenType, appId);
            }
            default -> {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR.getCode(), "请选择正确的生成代码模式");
            }
        };
    }

    /**
     * 生成HTML代码
     *
     * @param userMessage
     */
    public File htmlCodeGenerate(String userMessage) {
        AICodeGeneratorService aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAICodeServiceByCache();
        HtmlCodeResult result = aiCodeGeneratorService.generatorHtmlCode(userMessage);
        return codeFileSaver.htmlFileSave(result);
    }

    public File multiFileGenerate(String userMessage) {
        AICodeGeneratorService aiCodeGeneratorService = aiCodeGeneratorServiceFactory.getAICodeServiceByCache();
        MultiFileCodeResult result = aiCodeGeneratorService.generatorMultiFileCode(userMessage);
        return codeFileSaver.multiFileSave(result);
    }

    public Flux<String> processCodeStream(Flux<String> codeStream, CodeGenTypeEnum codeGenType, Long appId) {

        StringBuilder codeBuilder = new StringBuilder();

        return codeStream.doOnNext(code -> {
            codeBuilder.append(code);
        }).doOnComplete(() -> {
            try {
                String codeResult = codeBuilder.toString();
                // 解析代码
                Object code = CodeParseExecutor.executorCodeParser(codeResult, codeGenType);
                // 生成文件
                File file = CodeSaveExecutor.executorCodeSave(code, codeGenType, appId);
                log.info("生成文件成功：{}", file.getAbsolutePath());
            } catch (Exception e) {
                throw new BusinessException(ErrorCode.SYSTEM_ERROR.getCode(), "生成代码失败");
            }
        });

    }

}
