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
 * {@link DescribeRulesResponseBody} extends {@link TeaModel}
 *
 * <p>DescribeRulesResponseBody</p>
 */
public class DescribeRulesResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("IsSubscribe")
    private Long isSubscribe;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("RuleGroupName")
    private String ruleGroupName;

    @com.aliyun.core.annotation.NameInMap("RuleGroupTemplateId")
    private String ruleGroupTemplateId;

    @com.aliyun.core.annotation.NameInMap("RuleGroupTemplateName")
    private String ruleGroupTemplateName;

    @com.aliyun.core.annotation.NameInMap("Rules")
    private java.util.List<Rules> rules;

    @com.aliyun.core.annotation.NameInMap("TotalCount")
    private Integer totalCount;

    private DescribeRulesResponseBody(Builder builder) {
        this.isSubscribe = builder.isSubscribe;
        this.requestId = builder.requestId;
        this.ruleGroupName = builder.ruleGroupName;
        this.ruleGroupTemplateId = builder.ruleGroupTemplateId;
        this.ruleGroupTemplateName = builder.ruleGroupTemplateName;
        this.rules = builder.rules;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeRulesResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return isSubscribe
     */
    public Long getIsSubscribe() {
        return this.isSubscribe;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return ruleGroupName
     */
    public String getRuleGroupName() {
        return this.ruleGroupName;
    }

    /**
     * @return ruleGroupTemplateId
     */
    public String getRuleGroupTemplateId() {
        return this.ruleGroupTemplateId;
    }

    /**
     * @return ruleGroupTemplateName
     */
    public String getRuleGroupTemplateName() {
        return this.ruleGroupTemplateName;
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
        private Long isSubscribe; 
        private String requestId; 
        private String ruleGroupName; 
        private String ruleGroupTemplateId; 
        private String ruleGroupTemplateName; 
        private java.util.List<Rules> rules; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(DescribeRulesResponseBody model) {
            this.isSubscribe = model.isSubscribe;
            this.requestId = model.requestId;
            this.ruleGroupName = model.ruleGroupName;
            this.ruleGroupTemplateId = model.ruleGroupTemplateId;
            this.ruleGroupTemplateName = model.ruleGroupTemplateName;
            this.rules = model.rules;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The automatic update status of the rule group. Valid values:</p>
         * <ul>
         * <li><p>1: automatic update</p>
         * </li>
         * <li><p>2: no automatic update</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder isSubscribe(Long isSubscribe) {
            this.isSubscribe = isSubscribe;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>D7861F61-5B61-46CE-A47C-*</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The name of the regular expression rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>test111</p>
         */
        public Builder ruleGroupName(String ruleGroupName) {
            this.ruleGroupName = ruleGroupName;
            return this;
        }

        /**
         * <p>The ID of the regular expression rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>1012</p>
         */
        public Builder ruleGroupTemplateId(String ruleGroupTemplateId) {
            this.ruleGroupTemplateId = ruleGroupTemplateId;
            return this;
        }

        /**
         * <p>The name of the rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>rule_group_test</p>
         */
        public Builder ruleGroupTemplateName(String ruleGroupTemplateName) {
            this.ruleGroupTemplateName = ruleGroupTemplateName;
            return this;
        }

        /**
         * <p>The list of rules.</p>
         */
        public Builder rules(java.util.List<Rules> rules) {
            this.rules = rules;
            return this;
        }

        /**
         * <p>The total number of rules returned.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public DescribeRulesResponseBody build() {
            return new DescribeRulesResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link DescribeRulesResponseBody} extends {@link TeaModel}
     *
     * <p>DescribeRulesResponseBody</p>
     */
    public static class Rules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ApplicationType")
        private Integer applicationType;

        @com.aliyun.core.annotation.NameInMap("CveId")
        private String cveId;

        @com.aliyun.core.annotation.NameInMap("CveUrl")
        private String cveUrl;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("ProtectionType")
        private Integer protectionType;

        @com.aliyun.core.annotation.NameInMap("RiskLevel")
        private Integer riskLevel;

        @com.aliyun.core.annotation.NameInMap("RuleId")
        private Long ruleId;

        @com.aliyun.core.annotation.NameInMap("RuleName")
        private String ruleName;

        @com.aliyun.core.annotation.NameInMap("UpdateTime")
        private Long updateTime;

        private Rules(Builder builder) {
            this.applicationType = builder.applicationType;
            this.cveId = builder.cveId;
            this.cveUrl = builder.cveUrl;
            this.description = builder.description;
            this.protectionType = builder.protectionType;
            this.riskLevel = builder.riskLevel;
            this.ruleId = builder.ruleId;
            this.ruleName = builder.ruleName;
            this.updateTime = builder.updateTime;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Rules create() {
            return builder().build();
        }

        /**
         * @return applicationType
         */
        public Integer getApplicationType() {
            return this.applicationType;
        }

        /**
         * @return cveId
         */
        public String getCveId() {
            return this.cveId;
        }

        /**
         * @return cveUrl
         */
        public String getCveUrl() {
            return this.cveUrl;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return protectionType
         */
        public Integer getProtectionType() {
            return this.protectionType;
        }

        /**
         * @return riskLevel
         */
        public Integer getRiskLevel() {
            return this.riskLevel;
        }

        /**
         * @return ruleId
         */
        public Long getRuleId() {
            return this.ruleId;
        }

        /**
         * @return ruleName
         */
        public String getRuleName() {
            return this.ruleName;
        }

        /**
         * @return updateTime
         */
        public Long getUpdateTime() {
            return this.updateTime;
        }

        public static final class Builder {
            private Integer applicationType; 
            private String cveId; 
            private String cveUrl; 
            private String description; 
            private Integer protectionType; 
            private Integer riskLevel; 
            private Long ruleId; 
            private String ruleName; 
            private Long updateTime; 

            private Builder() {
            } 

            private Builder(Rules model) {
                this.applicationType = model.applicationType;
                this.cveId = model.cveId;
                this.cveUrl = model.cveUrl;
                this.description = model.description;
                this.protectionType = model.protectionType;
                this.riskLevel = model.riskLevel;
                this.ruleId = model.ruleId;
                this.ruleName = model.ruleName;
                this.updateTime = model.updateTime;
            } 

            /**
             * <p>The application type. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: general</li>
             * <li><strong>1</strong>: WordPress</li>
             * <li><strong>2</strong>: DedeCMS</li>
             * <li><strong>3</strong>: Discuz</li>
             * <li><strong>4</strong>: phpCMS</li>
             * <li><strong>5</strong>: ECShop</li>
             * <li><strong>6</strong>: ShopEx</li>
             * <li><strong>7</strong>: Drupal</li>
             * <li><strong>8</strong>: Joomla</li>
             * <li><strong>9</strong>: MetInfo</li>
             * <li><strong>10</strong>: Struts2</li>
             * <li><strong>11</strong>: SpringBoot</li>
             * <li><strong>12</strong>: JBoss</li>
             * <li><strong>13</strong>: WebLogic</li>
             * <li><strong>14</strong>: WebSphere</li>
             * <li><strong>15</strong>: Tomcat</li>
             * <li><strong>16</strong>: ES</li>
             * <li><strong>17</strong>: ThinkPHP</li>
             * <li><strong>18</strong>: Fastjson</li>
             * <li><strong>19</strong>: ImageMagick</li>
             * <li><strong>20</strong>: PHPWind</li>
             * <li><strong>21</strong>: PHPAdmin</li>
             * <li><strong>99</strong>: other</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>15</p>
             */
            public Builder applicationType(Integer applicationType) {
                this.applicationType = applicationType;
                return this;
            }

            /**
             * <p>The CVE ID.</p>
             * 
             * <strong>example:</strong>
             * <p>CVE-2021-*</p>
             */
            public Builder cveId(String cveId) {
                this.cveId = cveId;
                return this;
            }

            /**
             * <p>The CVE link.</p>
             * 
             * <strong>example:</strong>
             * <p><a href="https://avd.aliyun.com/">https://avd.aliyun.com/</a></p>
             */
            public Builder cveUrl(String cveUrl) {
                this.cveUrl = cveUrl;
                return this;
            }

            /**
             * <p>The description of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>Default</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The protection type. Valid values:</p>
             * <ul>
             * <li><strong>11</strong>: SQL injection      </li>
             * <li><strong>12</strong>: cross-site scripting (XSS)              </li>
             * <li><strong>13</strong>: code execute    </li>
             * <li><strong>14</strong>: CRLF      </li>
             * <li><strong>15</strong>: local file inclusion (LFI) </li>
             * <li><strong>16</strong>: remote file inclusion (RFI)</li>
             * <li><strong>17</strong>: webshell             </li>
             * <li><strong>19</strong>: cross-site request forgery            </li>
             * <li><strong>20</strong>: other               </li>
             * <li><strong>21</strong>: SEMA</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>11</p>
             */
            public Builder protectionType(Integer protectionType) {
                this.protectionType = protectionType;
                return this;
            }

            /**
             * <p>The risk level of the rule. Valid values:</p>
             * <ul>
             * <li><strong>0</strong>: high risk</li>
             * <li><strong>1</strong>: medium risk</li>
             * <li><strong>2</strong>: low risk</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>0</p>
             */
            public Builder riskLevel(Integer riskLevel) {
                this.riskLevel = riskLevel;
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
             * <p>The name of the rule.</p>
             * 
             * <strong>example:</strong>
             * <p>rules_41</p>
             */
            public Builder ruleName(String ruleName) {
                this.ruleName = ruleName;
                return this;
            }

            /**
             * <p>The time when the rule was updated.</p>
             * 
             * <strong>example:</strong>
             * <p>1684120148.0</p>
             */
            public Builder updateTime(Long updateTime) {
                this.updateTime = updateTime;
                return this;
            }

            public Rules build() {
                return new Rules(this);
            } 

        } 

    }
}
