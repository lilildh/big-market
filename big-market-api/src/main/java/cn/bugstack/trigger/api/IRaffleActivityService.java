package cn.bugstack.trigger.api;


import cn.bugstack.trigger.api.dto.*;
import cn.bugstack.types.model.Response;
import org.springframework.web.bind.annotation.RequestParam;

import java.math.BigDecimal;
import java.util.List;

/**
 * @author Fuzhengwei bugstack.cn @小傅哥
 * @description 抽奖活动服务
 * @create 2024-04-13 09:16
 */
public interface IRaffleActivityService {

    /**
     * 活动装配，数据预热缓存
     * @param activityId 活动ID
     * @return 装配结果
     */
    Response<Boolean> armory(Long activityId);

    /**
     * 活动抽奖接口
     * @param request 请求对象
     * @return 返回结果
     */
    Response<ActivityDrawResponseDTO> draw(ActivityDrawRequestDTO request);

    /**
     * 签到返现
     * @param userId 用户ID
     * @return 签到结果
     */
    Response<Boolean> calendarSignRebate(String userId);

    /**
     * 签到返现查询
     * @param userId 用户ID
     * @return 签到结果
     */
    Response<Boolean> isCalendarSignRebate(String userId);


    /**
     * 查询用户参与活动账户信息
     * @param request 请求对象
     * @return 账户信息
     */
    Response<UserActivityAccountResponseDTO> queryUserActivityAccount(UserActivityAccountRequestDTO request);

    /**
     * 积分支付兑换商品
     *
     * @param request 请求对象「用户ID、商品ID」
     * @return 兑换结果
     */
    Response<Boolean> creditPayExchangeSku(SkuProductShopCartRequestDTO request);


    /**
     * 查询sku商品集合
     *
     * @param activityId 活动ID
     * @return 商品集合
     */

    Response<List<SkuProductResponseDTO>> querySkuProductListByActivityId(Long activityId);


    /**
     * 查询用户积分账户
     *
     * @param userId 用户ID
     * @return 积分账户
     */
    Response<BigDecimal> queryUserCreditAccount(String userId);



}
