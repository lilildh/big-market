package cn.bugstack.infrastructure.persistent.dao;

import cn.bugstack.infrastructure.persistent.po.Award;
import cn.bugstack.infrastructure.persistent.po.StrategyRule;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;

import java.util.List;

@Mapper
public interface IStrategyRuleDao {


    List<StrategyRule> queryStrategyRuleList();

    String queryStrategyRuleValue(StrategyRule strategyRule);

    StrategyRule queryStrategyRule(StrategyRule strategyRuleReq);
}
