package cn.bugstack.domain.strategy.service.armory;


import java.util.Date;

public interface IStrategyDispatch {

    /**
     * 获取抽奖结果
     *
     * @param strategyId 策略ID
     * @return
     */
    Integer getRandomAwardId(Long strategyId);

    Integer getRandomAwardId(Long strategyId, String ruleWeightValue);

    /**
     * 根据策略ID和奖品ID，扣减奖品缓存库存
     *
     * @param strategyId 策略ID
     * @param awardId    奖品ID
     * @return 扣减结果
     */
    Boolean subtractionAwardStock(Long strategyId, Integer awardId, Date endDateTime);
}
