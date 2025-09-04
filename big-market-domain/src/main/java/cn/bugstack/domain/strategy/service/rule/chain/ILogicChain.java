package cn.bugstack.domain.strategy.service.rule.chain;

import cn.bugstack.domain.strategy.service.rule.chain.factory.DefaultChainFactory;

public interface ILogicChain extends ILogicChainArmory, Cloneable{
    /**
     * 抽奖策略
     * @param strategyId
     * @param userId
     * @return awardId 奖品ID
     */
    DefaultChainFactory.StrategyAwardVO  logic(String userId, Long strategyId);
}
