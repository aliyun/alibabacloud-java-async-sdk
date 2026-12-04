// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sas20181203.models;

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
 * {@link GetSensitiveDefineRuleConfigResponseBody} extends {@link TeaModel}
 *
 * <p>GetSensitiveDefineRuleConfigResponseBody</p>
 */
public class GetSensitiveDefineRuleConfigResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("Code")
    private String code;

    @com.aliyun.core.annotation.NameInMap("Data")
    private Data data;

    @com.aliyun.core.annotation.NameInMap("Message")
    private String message;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("Success")
    private Boolean success;

    private GetSensitiveDefineRuleConfigResponseBody(Builder builder) {
        this.code = builder.code;
        this.data = builder.data;
        this.message = builder.message;
        this.requestId = builder.requestId;
        this.success = builder.success;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetSensitiveDefineRuleConfigResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return code
     */
    public String getCode() {
        return this.code;
    }

    /**
     * @return data
     */
    public Data getData() {
        return this.data;
    }

    /**
     * @return message
     */
    public String getMessage() {
        return this.message;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return success
     */
    public Boolean getSuccess() {
        return this.success;
    }

    public static final class Builder {
        private String code; 
        private Data data; 
        private String message; 
        private String requestId; 
        private Boolean success; 

        private Builder() {
        } 

        private Builder(GetSensitiveDefineRuleConfigResponseBody model) {
            this.code = model.code;
            this.data = model.data;
            this.message = model.message;
            this.requestId = model.requestId;
            this.success = model.success;
        } 

        /**
         * <p>The status code returned for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>200</p>
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * <p>The details of the returned data.</p>
         */
        public Builder data(Data data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The message returned for the request.</p>
         * 
         * <strong>example:</strong>
         * <p>successful</p>
         */
        public Builder message(String message) {
            this.message = message;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>7E0618A9-D5EF-4220-9471-C42B5E92****</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>Indicates whether the query was successful. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: Successful.</li>
         * <li><strong>false</strong>: Failed.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder success(Boolean success) {
            this.success = success;
            return this;
        }

        public GetSensitiveDefineRuleConfigResponseBody build() {
            return new GetSensitiveDefineRuleConfigResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetSensitiveDefineRuleConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetSensitiveDefineRuleConfigResponseBody</p>
     */
    public static class RuleList extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("RuleKey")
        private String ruleKey;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("Selected")
        private Boolean selected;

        private RuleList(Builder builder) {
            this.ruleKey = builder.ruleKey;
            this.ruleName = builder.ruleName;
            this.selected = builder.selected;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleList create() {
            return builder().build();
        }

        /**
         * @return ruleKey
         */
        public String getRuleKey() {
            return this.ruleKey;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return selected
         */
        public Boolean getSelected() {
            return this.selected;
        }

        public static final class Builder {
            private String ruleKey; 
            private String ruleName; 
            private Boolean selected; 

            private Builder() {
            } 

            private Builder(RuleList model) {
                this.ruleKey = model.ruleKey;
                this.ruleName = model.ruleName;
                this.selected = model.selected;
            } 

            /**
             * <p>The keyword of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>huaweicloud_ak</p>
             */
            public Builder ruleKey(String ruleKey) {
                this.ruleKey = ruleKey;
                return this;
            }

            /**
             * <p>The name of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>huaweicloud_ak</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>Specifies whether the rule is selected. Valid values:</p>
             * <ul>
             * <li><strong>true</strong>: Selected.</li>
             * <li><strong>false</strong>: Not selected.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>true</p>
             */
            public Builder selected(Boolean selected) {
                this.selected = selected;
                return this;
            }

            public RuleList build() {
                return new RuleList(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSensitiveDefineRuleConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetSensitiveDefineRuleConfigResponseBody</p>
     */
    public static class RuleTree extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ClassKey")
        private String classKey;

        @com.aliyun.core.annotation.NameInMap("ClassName")
        private String className;

        @com.aliyun.core.annotation.NameInMap("RuleList")
        private java.util.List<RuleList> ruleList;

        private RuleTree(Builder builder) {
            this.classKey = builder.classKey;
            this.className = builder.className;
            this.ruleList = builder.ruleList;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RuleTree create() {
            return builder().build();
        }

        /**
         * @return classKey
         */
        public String getClassKey() {
            return this.classKey;
        }

        /**
         * @return className
         */
        public String getClassName() {
            return this.className;
        }

        /**
         * @return ruleList
         */
        public java.util.List<RuleList> getRuleList() {
            return this.ruleList;
        }

        public static final class Builder {
            private String classKey; 
            private String className; 
            private java.util.List<RuleList> ruleList; 

            private Builder() {
            } 

            private Builder(RuleTree model) {
                this.classKey = model.classKey;
                this.className = model.className;
                this.ruleList = model.ruleList;
            } 

            /**
             * <p>The keyword of the check item category.</p>
             * 
             * <strong>example:</strong>
             * <p>password</p>
             */
            public Builder classKey(String classKey) {
                this.classKey = classKey;
                return this;
            }

            /**
             * <p>The name of the check item category.</p>
             * 
             * <strong>example:</strong>
             * <p>password</p>
             */
            public Builder className(String className) {
                this.className = className;
                return this;
            }

            /**
             * <p>The list of check item rules.</p>
             */
            public Builder ruleList(java.util.List<RuleList> ruleList) {
                this.ruleList = ruleList;
                return this;
            }

            public RuleTree build() {
                return new RuleTree(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetSensitiveDefineRuleConfigResponseBody} extends {@link TeaModel}
     *
     * <p>GetSensitiveDefineRuleConfigResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EnableNewRule")
        private Integer enableNewRule;

        @com.aliyun.core.annotation.NameInMap("Id")
        private Long id;

        @com.aliyun.core.annotation.NameInMap("RuleCount")
        private Integer ruleCount;

        @com.aliyun.core.annotation.NameInMap("RuleTree")
        private java.util.List<RuleTree> ruleTree;

        @com.aliyun.core.annotation.NameInMap("SelectedCount")
        private Integer selectedCount;

        private Data(Builder builder) {
            this.enableNewRule = builder.enableNewRule;
            this.id = builder.id;
            this.ruleCount = builder.ruleCount;
            this.ruleTree = builder.ruleTree;
            this.selectedCount = builder.selectedCount;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return enableNewRule
         */
        public Integer getEnableNewRule() {
            return this.enableNewRule;
        }

        /**
         * @return id
         */
        public Long getId() {
            return this.id;
        }

        /**
         * @return ruleCount
         */
        public Integer getRuleCount() {
            return this.ruleCount;
        }

        /**
         * @return ruleTree
         */
        public java.util.List<RuleTree> getRuleTree() {
            return this.ruleTree;
        }

        /**
         * @return selectedCount
         */
        public Integer getSelectedCount() {
            return this.selectedCount;
        }

        public static final class Builder {
            private Integer enableNewRule; 
            private Long id; 
            private Integer ruleCount; 
            private java.util.List<RuleTree> ruleTree; 
            private Integer selectedCount; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.enableNewRule = model.enableNewRule;
                this.id = model.id;
                this.ruleCount = model.ruleCount;
                this.ruleTree = model.ruleTree;
                this.selectedCount = model.selectedCount;
            } 

            /**
             * <p>Specifies whether automatic checking is enabled for new rules. This takes effect only for agentless checks. Valid values:</p>
             * <ul>
             * <li><p><strong>0</strong>: Disabled.</p>
             * </li>
             * <li><p><strong>1</strong>: Enabled.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder enableNewRule(Integer enableNewRule) {
                this.enableNewRule = enableNewRule;
                return this;
            }

            /**
             * <p>The ID of the custom configuration.</p>
             * 
             * <strong>example:</strong>
             * <p>44616</p>
             */
            public Builder id(Long id) {
                this.id = id;
                return this;
            }

            /**
             * <p>The total number of check items.</p>
             * 
             * <strong>example:</strong>
             * <p>100</p>
             */
            public Builder ruleCount(Integer ruleCount) {
                this.ruleCount = ruleCount;
                return this;
            }

            /**
             * <p>The check item rule tree.</p>
             */
            public Builder ruleTree(java.util.List<RuleTree> ruleTree) {
                this.ruleTree = ruleTree;
                return this;
            }

            /**
             * <p>The number of selected check items.</p>
             * 
             * <strong>example:</strong>
             * <p>99</p>
             */
            public Builder selectedCount(Integer selectedCount) {
                this.selectedCount = selectedCount;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
