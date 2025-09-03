package cn.bugstack.trigger.api.dto;

import lombok.Data;

@Data
public class RaffleStrategyRuleWeightRequestDTO {

    /**
     * 用户ID
     */
    private String userId;

    /**
     * 活动ID
     */
    private Long activityId;

}
