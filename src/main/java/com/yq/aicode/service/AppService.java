package com.yq.aicode.service;

import com.mybatisflex.core.query.QueryWrapper;
import com.mybatisflex.core.service.IService;
import com.yq.aicode.model.App;
import com.yq.aicode.model.User;
import com.yq.aicode.model.dto.app.AppQueryRequest;
import com.yq.aicode.model.vo.app.AppVO;
import org.springframework.http.codec.ServerSentEvent;
import reactor.core.publisher.Flux;

import java.util.List;

/**
 * 应用 服务层。
 *
 * @author liyongqing
 */
public interface AppService extends IService<App> {

    /**
     * 创建应用
     *
     * @param appId     应用 id
     * @param message   初始化提示
     * @param loginUser 登录用户
     * @return 应用 id
     */
    Flux<ServerSentEvent<String>> chatToGenCode(Long appId, String message, User loginUser);

    /**
     * 获取应用视图对象
     *
     * @param app
     * @return
     */
    AppVO getAppVO(App app);

    /**
     * 获取查询条件
     *
     * @param appQueryRequest
     * @return
     */
    QueryWrapper getQueryWrapper(AppQueryRequest appQueryRequest);

    List<AppVO> getAppVOList(List<App> appList);

    /**
     * 部署应用
     *
     * @param appId     应用 id
     * @param loginUser 登录用户
     * @return 应用 id
     */
    String deployApp(Long appId, User loginUser);
}
