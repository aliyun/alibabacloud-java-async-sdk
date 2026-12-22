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
 * {@link DescribeProtectionModuleRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeProtectionModuleRulesResponseBody</p>
 */
public class DescribeProtectionModuleRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Rules")
    private java.util.List<Rules> rules;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeProtectionModuleRulesResponseBody(Builder builder) {
        this.requestId = builder.requestId;
        this.rules = builder.rules;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeProtectionModuleRulesResponseBody create() {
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
     * @return rules
     */
    public java.util.List<Rules> getRules() {
        return this.rules;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private String requestId; 
        private java.util.List<Rules> rules; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeProtectionModuleRulesResponseBody model) {
            this.requestId = model.requestId;
            this.rules = model.rules;
            this.totalCount = model.totalCount;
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
         * <p>The rule configuration information, including the rule ID, creation time, and status.</p>
         */
        public Builder rules(java.util.List<Rules> rules) {
            this.rules = rules;
            return this;
        }

        /**
         * <p>The total number of queried rule configurations.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeProtectionModuleRulesResponseBody build() {
            return new DescribeProtectionModuleRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeProtectionModuleRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeProtectionModuleRulesResponseBody</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Content")
        private java.util.Map<String, ?> content;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private Long ruleId;

        @com.aliyun.core.annotation.NameInMap("Status")
        private Long status;

        @com.aliyun.core.annotation.NameInMap("Time")
        private Long time;

        @com.aliyun.core.annotation.NameInMap("Version")
        private Long version;

        private Rules(Builder builder) {
            this.content = builder.content;
            this.ruleId = builder.ruleId;
            this.status = builder.status;
            this.time = builder.time;
            this.version = builder.version;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return content
         */
        public java.util.Map<String, ?> getContent() {
            return this.content;
        }

        /**
         * @return ruleId
         */
        public Long getRuleId() {
            return this.ruleId;
        }

        /**
         * @return status
         */
        public Long getStatus() {
            return this.status;
        }

        /**
         * @return time
         */
        public Long getTime() {
            return this.time;
        }

        /**
         * @return version
         */
        public Long getVersion() {
            return this.version;
        }

        public static final class Builder {
            private java.util.Map<String, ?> content; 
            private Long ruleId; 
            private Long status; 
            private Long time; 
            private Long version; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.content = model.content;
                this.ruleId = model.ruleId;
                this.status = model.status;
                this.time = model.time;
                this.version = model.version;
            } 

            /**
             * <p>The configuration content of the rule, which is converted into a JSON string constructed by a series of parameters.</p>
             * <blockquote>
             * <p>The specific parameters involved vary based on the specified protection feature module configuration (<strong>DefenseType</strong>). For more information, see the specific description of the <strong>Content</strong> parameter.</p>
             * </blockquote>
             * 
             * <strong>example:</strong>
             * <p>{&quot;count&quot;:60,&quot;interval&quot;:60,&quot;ttl&quot;:300}</p>
             */
            public Builder content(java.util.Map<String, ?> content) {
                this.content = content;
                return this;
            }

            /**
             * <p>The ID of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>42755</p>
             */
            public Builder ruleId(Long ruleId) {
                this.ruleId = ruleId;
                return this;
            }

            /**
             * <p>The status of the rule. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: disabled.</p>
             * </li>
             * <li><p><strong>1</strong>: enabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder status(Long status) {
                this.status = status;
                return this;
            }

            /**
             * <p>The time when the rule was created. The value is a UNIX timestamp. Unit: seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>1570700044</p>
             */
            public Builder time(Long time) {
                this.time = time;
                return this;
            }

            /**
             * <p>The version number of the current rule configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder version(Long version) {
                this.version = version;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
}
