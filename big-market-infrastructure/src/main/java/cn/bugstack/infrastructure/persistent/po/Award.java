package cn.bugstack.infrastructure.persistent.po;

import lombok.Data;

@Data
public class Award {

        /** 自增ID */
        private Long id;
        /** 奖品ID */
        private Long awardId;
        /** 奖品对接标识 - 每一个都是一个对应的发奖策略 */
        private Long awardKey;
        /** 奖品配置信息 */
        private Long awardConfig;
        /** 奖品描述 */
        private Long awardDesc;
        /** 创建时间 */
        private Long createTime;
        /** 修改时间 */
        private Long updateTime;
}
