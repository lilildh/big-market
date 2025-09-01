package cn.bugstack.domain.rebate.model.valobj;

import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public enum BehaviorTypeVO {


    SIGN("sign","签到"),
    OPENAI_PAY("openaiPay","OpenAI支付完成");


    private final String code;
    private final String desc;
}
