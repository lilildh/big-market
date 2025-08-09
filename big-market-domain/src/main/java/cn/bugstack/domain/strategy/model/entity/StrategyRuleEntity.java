package cn.bugstack.domain.strategy.model.entity;

import cn.bugstack.types.common.Constants;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.*;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class StrategyRuleEntity {
    /**
     * 抽奖策略ID
     */
    private Long strategyId;
    /**
     * 抽奖奖品ID
     */
    private Integer awardId;
    /**
     * 抽奖规则类型【1-策略规则、2-奖品规则】
     */
    private Integer ruleType;
    /**
     * 抽奖规则类型【rule_lock】
     */
    private String ruleValue;
    /**
     * 抽奖规则比值
     */
    private String ruleModel;
    /**
     * 抽奖规则描述
     */
    private String ruleDesc;

    public Map<String, List<Integer>> getRuleWeightValues() {
        if (!ruleModel.equals("rule_weight")) return null;
        String[] ruleValueArray = ruleValue.split(Constants.SPACE);
        Map<String, List<Integer>> ruleWeightValues = new HashMap<>();
        for (String ruleValueItem : ruleValueArray) {
            String[] k = ruleValueItem.split(Constants.COLON);
            if (k.length != 2) {
                throw new IllegalArgumentException("rule_weight rule_rule invalid input format" + ruleValueItem);
            }
            String[] split = k[1].split(Constants.SPLIT);
            List<Integer> values = new ArrayList<>(split.length);
            for (String s : split) {
                values.add(Integer.parseInt(s));
            }
            ruleWeightValues.put(ruleValueItem, values);
        }
        return ruleWeightValues;
    }
}
