// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20190910.models;

import com.aliyun.sdk.gateway.pop.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.pop.models.*;

/**
 * 
 * {@link DescribeRuleGroupsResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRuleGroupsResponseBody</p>
 */
public class DescribeRuleGroupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RuleGroups")
    private java.util.List<RuleGroups> ruleGroups;

    @com.aliyun.core.annotation.NameInMap("TaskStatus")
    private Integer taskStatus;

    @com.aliyun.core.annotation.NameInMap("Total")
    private Integer total;

    @com.aliyun.core.annotation.NameInMap("WafTaskId")
    private String wafTaskId;

    private DescribeRuleGroupsResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.ruleGroups = builder.ruleGroups;
        this.taskStatus = builder.taskStatus;
        this.total = builder.total;
        this.wafTaskId = builder.wafTaskId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRuleGroupsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return ruleGroups
     */
    public java.util.List<RuleGroups> getRuleGroups() {
        return this.ruleGroups;
    }

    /**
     * @return taskStatus
     */
    public Integer getTaskStatus() {
        return this.taskStatus;
    }

    /**
     * @return total
     */
    public Integer getTotal() {
        return this.total;
    }

    /**
     * @return wafTaskId
     */
    public String getWafTaskId() {
        return this.wafTaskId;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<RuleGroups> ruleGroups; 
        private Integer taskStatus; 
        private Integer total; 
        private String wafTaskId; 

        private Builder() {
        } 

        private Builder(DescribeRuleGroupsResponseBody model) {
            this.requestId = model.requestId;
            this.ruleGroups = model.ruleGroups;
            this.taskStatus = model.taskStatus;
            this.total = model.total;
            this.wafTaskId = model.wafTaskId;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>02E9A4B8-90FB-5F41-A049-*</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The list of rule groups.</p>
         */
        public Builder ruleGroups(java.util.List<RuleGroups> ruleGroups) {
            this.ruleGroups = ruleGroups;
            return this;
        }

        /**
         * <p>The execution status of the current request. Valid values: </p>
         * <ul>
         * <li><strong>0</strong>: The task is waiting to be executed.  </li>
         * <li><strong>1</strong>: The task is being executed.  </li>
         * <li><strong>2</strong>: The task is completed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder taskStatus(Integer taskStatus) {
            this.taskStatus = taskStatus;
            return this;
        }

        /**
         * <p>The total number of returned entries.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder total(Integer total) {
            this.total = total;
            return this;
        }

        /**
         * <p>The ID of the WAF request.</p>
         * 
         * <strong>example:</strong>
         * <p>123</p>
         */
        public Builder wafTaskId(String wafTaskId) {
            this.wafTaskId = wafTaskId;
            return this;
        }

        public DescribeRuleGroupsResponseBody build() {
            return new DescribeRuleGroupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRuleGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRuleGroupsResponseBody</p>
     */
    public static class RuleGroups extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Desc")
        private String desc;

        @com.aliyun.core.annotation.NameInMap("DomainList")
        private java.util.List<String> domainList;

        @com.aliyun.core.annotation.NameInMap("Name")
        private String name;

        @com.aliyun.core.annotation.NameInMap("PolicyId")
        private Long policyId;

        @com.aliyun.core.annotation.NameInMap("RuleCnt")
        private Integer ruleCnt;

        @com.aliyun.core.annotation.NameInMap("RuleGroupTemplateName")
        private String ruleGroupTemplateName;

        @com.aliyun.core.annotation.NameInMap("RuleGroupUpdateTime")
        private Long ruleGroupUpdateTime;

        @com.aliyun.core.annotation.NameInMap("TemplatePolicyId")
        private Long templatePolicyId;

        @com.aliyun.core.annotation.NameInMap("Type")
        private Integer type;

        @com.aliyun.core.annotation.NameInMap("WafVersion")
        private Long wafVersion;

        private RuleGroups(Builder builder) {
            this.desc = builder.desc;
            this.domainList = builder.domainList;
            this.name = builder.name;
            this.policyId = builder.policyId;
            this.ruleCnt = builder.ruleCnt;
            this.ruleGroupTemplateName = builder.ruleGroupTemplateName;
            this.ruleGroupUpdateTime = builder.ruleGroupUpdateTime;
            this.templatePolicyId = builder.templatePolicyId;
            this.type = builder.type;
            this.wafVersion = builder.wafVersion;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleGroups create() {
            return builder().build();
        }

        /**
         * @return desc
         */
        public String getDesc() {
            return this.desc;
        }

        /**
         * @return domainList
         */
        public java.util.List<String> getDomainList() {
            return this.domainList;
        }

        /**
         * @return name
         */
        public String getName() {
            return this.name;
        }

        /**
         * @return policyId
         */
        public Long getPolicyId() {
            return this.policyId;
        }

        /**
         * @return ruleCnt
         */
        public Integer getRuleCnt() {
            return this.ruleCnt;
        }

        /**
         * @return ruleGroupTemplateName
         */
        public String getRuleGroupTemplateName() {
            return this.ruleGroupTemplateName;
        }

        /**
         * @return ruleGroupUpdateTime
         */
        public Long getRuleGroupUpdateTime() {
            return this.ruleGroupUpdateTime;
        }

        /**
         * @return templatePolicyId
         */
        public Long getTemplatePolicyId() {
            return this.templatePolicyId;
        }

        /**
         * @return type
         */
        public Integer getType() {
            return this.type;
        }

        /**
         * @return wafVersion
         */
        public Long getWafVersion() {
            return this.wafVersion;
        }

        public static final class Builder {
            private String desc; 
            private java.util.List<String> domainList; 
            private String name; 
            private Long policyId; 
            private Integer ruleCnt; 
            private String ruleGroupTemplateName; 
            private Long ruleGroupUpdateTime; 
            private Long templatePolicyId; 
            private Integer type; 
            private Long wafVersion; 

            private Builder() {
            } 

            private Builder(RuleGroups model) {
                this.desc = model.desc;
                this.domainList = model.domainList;
                this.name = model.name;
                this.policyId = model.policyId;
                this.ruleCnt = model.ruleCnt;
                this.ruleGroupTemplateName = model.ruleGroupTemplateName;
                this.ruleGroupUpdateTime = model.ruleGroupUpdateTime;
                this.templatePolicyId = model.templatePolicyId;
                this.type = model.type;
                this.wafVersion = model.wafVersion;
            } 

            /**
             * <p>The description of the rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>desc</p>
             */
            public Builder desc(String desc) {
                this.desc = desc;
                return this;
            }

            /**
             * <p>The list of domain names that reference the current rule group.</p>
             */
            public Builder domainList(java.util.List<String> domainList) {
                this.domainList = domainList;
                return this;
            }

            /**
             * <p>The name of the rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>rule_group_test</p>
             */
            public Builder name(String name) {
                this.name = name;
                return this;
            }

            /**
             * <p>The ID of the rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>116562</p>
             */
            public Builder policyId(Long policyId) {
                this.policyId = policyId;
                return this;
            }

            /**
             * <p>The number of rules in the rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder ruleCnt(Integer ruleCnt) {
                this.ruleCnt = ruleCnt;
                return this;
            }

            /**
             * <p>The name of the rule template.</p>
             * 
             * <strong>example:</strong>
             * <p>rule_group_test</p>
             */
            public Builder ruleGroupTemplateName(String ruleGroupTemplateName) {
                this.ruleGroupTemplateName = ruleGroupTemplateName;
                return this;
            }

            /**
             * <p>The time when the rule group was updated. The value is a UNIX timestamp accurate to seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1711445265</p>
             */
            public Builder ruleGroupUpdateTime(Long ruleGroupUpdateTime) {
                this.ruleGroupUpdateTime = ruleGroupUpdateTime;
                return this;
            }

            /**
             * <p>The rule group template.</p>
             * 
             * <strong>example:</strong>
             * <p>1102</p>
             */
            public Builder templatePolicyId(Long templatePolicyId) {
                this.templatePolicyId = templatePolicyId;
                return this;
            }

            /**
             * <p>The type of the rule group. Valid values:</p>
             * <ul>
             * <li><strong>10</strong>: system rule group</li>
             * <li><strong>1</strong>: custom rule group</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder type(Integer type) {
                this.type = type;
                return this;
            }

            /**
             * <p>The version number of the current configuration. This parameter is used to implement optimistic locking.</p>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder wafVersion(Long wafVersion) {
                this.wafVersion = wafVersion;
                return this;
            }

            public RuleGroups build() {
                return new RuleGroups(this);
            } 

        } 

    }
}
