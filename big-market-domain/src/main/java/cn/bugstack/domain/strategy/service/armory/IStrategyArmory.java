package cn.bugstack.domain.strategy.service.armory;

public interface IStrategyArmory {

    /**
     * 装配策略抽奖配置
     * @param strategyId 策略ID
     * @return
     */
    boolean assembleLotteryStrategy(Long strategyId);

    boolean assembleLotteryStrategyByActivityId(Long activityId);

}
