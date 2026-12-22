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
 * {@link DescribeDomainRuleGroupResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeDomainRuleGroupResponseBody</p>
 */
public class DescribeDomainRuleGroupResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RuleGroupId")
    private Long ruleGroupId;

    @com.aliyun.core.annotation.NameInMap("WafAiStatus")
    private Integer wafAiStatus;

    private DescribeDomainRuleGroupResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.ruleGroupId = builder.ruleGroupId;
        this.wafAiStatus = builder.wafAiStatus;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeDomainRuleGroupResponseBody create() {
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
     * @return ruleGroupId
     */
    public Long getRuleGroupId() {
        return this.ruleGroupId;
    }

    /**
     * @return wafAiStatus
     */
    public Integer getWafAiStatus() {
        return this.wafAiStatus;
    }

    public static final class Builder {
        private String requestId; 
        private Long ruleGroupId; 
        private Integer wafAiStatus; 

        private Builder() {
        } 

        private Builder(DescribeDomainRuleGroupResponseBody model) {
            this.requestId = model.requestId;
            this.ruleGroupId = model.ruleGroupId;
            this.wafAiStatus = model.wafAiStatus;
        } 

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-6B19160D5EB0</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the protection rule group bound to the domain name. Valid values:</p>
         * <ul>
         * <li><strong>1011</strong>: the built-in strict rule group of WAF.</li>
         * <li><strong>1012</strong>: the built-in medium rule group of WAF.</li>
         * <li><strong>1013</strong>: the built-in loose rule group of WAF.</li>
         * </ul>
         * <p>Other values indicate the IDs of custom rule groups.</p>
         * 
         * <strong>example:</strong>
         * <p>1012</p>
         */
        public Builder ruleGroupId(Long ruleGroupId) {
            this.ruleGroupId = ruleGroupId;
            return this;
        }

        /**
         * <p>The status of the intelligent rule hosting feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disabled.</li>
         * <li><strong>1</strong>: enabled.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder wafAiStatus(Integer wafAiStatus) {
            this.wafAiStatus = wafAiStatus;
            return this;
        }

        public DescribeDomainRuleGroupResponseBody build() {
            return new DescribeDomainRuleGroupResponseBody(this);
        } 

    } 

}
