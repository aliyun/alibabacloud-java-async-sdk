// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.epg20260715.models;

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
 * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
 *
 * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
 */
public class GetEgressProxyRuleGroupAttributeResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("CreateTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
    private String egressProxyIpPoolId;

    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupId")
    private String egressProxyRuleGroupId;

    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupName")
    private String egressProxyRuleGroupName;

    @com.aliyun.core.annotation.NameInMap("EgressProxyRules")
    private EgressProxyRules egressProxyRules;

    @com.aliyun.core.annotation.NameInMap("ForwardPolicy")
    private ForwardPolicy forwardPolicy;

    @com.aliyun.core.annotation.NameInMap("RequestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("Status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("Tags")
    private java.util.List<Tags> tags;

    private GetEgressProxyRuleGroupAttributeResponseBody(Builder builder) {
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
        this.egressProxyRuleGroupId = builder.egressProxyRuleGroupId;
        this.egressProxyRuleGroupName = builder.egressProxyRuleGroupName;
        this.egressProxyRules = builder.egressProxyRules;
        this.forwardPolicy = builder.forwardPolicy;
        this.requestId = builder.requestId;
        this.resourceGroupId = builder.resourceGroupId;
        this.status = builder.status;
        this.tags = builder.tags;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetEgressProxyRuleGroupAttributeResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return egressProxyIpPoolId
     */
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
    }

    /**
     * @return egressProxyRuleGroupId
     */
    public String getEgressProxyRuleGroupId() {
        return this.egressProxyRuleGroupId;
    }

    /**
     * @return egressProxyRuleGroupName
     */
    public String getEgressProxyRuleGroupName() {
        return this.egressProxyRuleGroupName;
    }

    /**
     * @return egressProxyRules
     */
    public EgressProxyRules getEgressProxyRules() {
        return this.egressProxyRules;
    }

    /**
     * @return forwardPolicy
     */
    public ForwardPolicy getForwardPolicy() {
        return this.forwardPolicy;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tags
     */
    public java.util.List<Tags> getTags() {
        return this.tags;
    }

    public static final class Builder {
        private String createTime; 
        private String description; 
        private String egressProxyIpPoolId; 
        private String egressProxyRuleGroupId; 
        private String egressProxyRuleGroupName; 
        private EgressProxyRules egressProxyRules; 
        private ForwardPolicy forwardPolicy; 
        private String requestId; 
        private String resourceGroupId; 
        private String status; 
        private java.util.List<Tags> tags; 

        private Builder() {
        } 

        private Builder(GetEgressProxyRuleGroupAttributeResponseBody model) {
            this.createTime = model.createTime;
            this.description = model.description;
            this.egressProxyIpPoolId = model.egressProxyIpPoolId;
            this.egressProxyRuleGroupId = model.egressProxyRuleGroupId;
            this.egressProxyRuleGroupName = model.egressProxyRuleGroupName;
            this.egressProxyRules = model.egressProxyRules;
            this.forwardPolicy = model.forwardPolicy;
            this.requestId = model.requestId;
            this.resourceGroupId = model.resourceGroupId;
            this.status = model.status;
            this.tags = model.tags;
        } 

        /**
         * <p>The time when the egress rule group was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
         * 
         * <strong>example:</strong>
         * <p>2025-10-16T15:34:56Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The description of the egress proxy rule group. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The ID of the egress IP pool associated with the egress proxy rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }

        /**
         * <p>The ID of the egress proxy rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eprg-uf60966a9633667c****</p>
         */
        public Builder egressProxyRuleGroupId(String egressProxyRuleGroupId) {
            this.egressProxyRuleGroupId = egressProxyRuleGroupId;
            return this;
        }

        /**
         * <p>The name of the egress proxy rule group. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyRuleGroupName(String egressProxyRuleGroupName) {
            this.egressProxyRuleGroupName = egressProxyRuleGroupName;
            return this;
        }

        /**
         * <p>The list of egress proxy rules. The rules are grouped by effective phase and sorted by priority in ascending order within the same phase.</p>
         */
        public Builder egressProxyRules(EgressProxyRules egressProxyRules) {
            this.egressProxyRules = egressProxyRules;
            return this;
        }

        /**
         * <p>The forwarding policy. This field is not returned when the forwarding mode is Direct and no upstream proxy is associated.</p>
         */
        public Builder forwardPolicy(ForwardPolicy forwardPolicy) {
            this.forwardPolicy = forwardPolicy;
            return this;
        }

        /**
         * <p>The ID of the request.</p>
         * 
         * <strong>example:</strong>
         * <p>01A05AB5-5BED-56ED-8EE9-304FBC2F8537</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfmzvr2nr****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The status of the egress rule group. Valid values:</p>
         * <ul>
         * <li><p><strong>Provisioning</strong>: creating</p>
         * </li>
         * <li><p><strong>Available</strong>: available</p>
         * </li>
         * <li><p><strong>Configuring</strong>: changing specifications</p>
         * </li>
         * <li><p><strong>Attaching</strong>: attaching</p>
         * </li>
         * <li><p><strong>Detaching</strong>: detaching</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Available</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The tags of the egress rule group.</p>
         */
        public Builder tags(java.util.List<Tags> tags) {
            this.tags = tags;
            return this;
        }

        public GetEgressProxyRuleGroupAttributeResponseBody build() {
            return new GetEgressProxyRuleGroupAttributeResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class Conditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        private java.util.List<String> conditionValues;

        private Conditions(Builder builder) {
            this.conditionKey = builder.conditionKey;
            this.conditionOperator = builder.conditionOperator;
            this.conditionValues = builder.conditionValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Conditions create() {
            return builder().build();
        }

        /**
         * @return conditionKey
         */
        public String getConditionKey() {
            return this.conditionKey;
        }

        /**
         * @return conditionOperator
         */
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        /**
         * @return conditionValues
         */
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

        public static final class Builder {
            private String conditionKey; 
            private String conditionOperator; 
            private java.util.List<String> conditionValues; 

            private Builder() {
            } 

            private Builder(Conditions model) {
                this.conditionKey = model.conditionKey;
                this.conditionOperator = model.conditionOperator;
                this.conditionValues = model.conditionValues;
            } 

            /**
             * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
             * <ul>
             * <li><p><strong>request:SourceIp</strong>: the source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: the destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: the URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: the HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: the User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: the Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: the HTTP request header. Used with string operators. Supported in the PreRequest phase. When used, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: the request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>request:DestinationDomain</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>StringEquals</p>
             */
            public Builder conditionOperator(String conditionOperator) {
                this.conditionOperator = conditionOperator;
                return this;
            }

            /**
             * <p>The list of condition values.</p>
             */
            public Builder conditionValues(java.util.List<String> conditionValues) {
                this.conditionValues = conditionValues;
                return this;
            }

            public Conditions build() {
                return new Conditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class PostResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        private java.util.List<Conditions> conditions;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleId")
        private String egressProxyRuleId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        private PostResponse(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.egressProxyRuleId = builder.egressProxyRuleId;
            this.egressProxyRuleName = builder.egressProxyRuleName;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PostResponse create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return conditions
         */
        public java.util.List<Conditions> getConditions() {
            return this.conditions;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return egressProxyRuleId
         */
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        /**
         * @return egressProxyRuleName
         */
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private String action; 
            private java.util.List<Conditions> conditions; 
            private String createTime; 
            private String description; 
            private String egressProxyRuleId; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PostResponse model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.createTime = model.createTime;
                this.description = model.description;
                this.egressProxyRuleId = model.egressProxyRuleId;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
             * </li>
             * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
             */
            public Builder conditions(java.util.List<Conditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2026-01-15T11:58:34Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress proxy rule.</p>
             * 
             * <strong>example:</strong>
             * <p>epr-gw80bb6a91dbb775****</p>
             */
            public Builder egressProxyRuleId(String egressProxyRuleId) {
                this.egressProxyRuleId = egressProxyRuleId;
                return this;
            }

            /**
             * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress proxy rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Rule priorities must be unique within the same phase of a rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>3</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public PostResponse build() {
                return new PostResponse(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class PreDnsConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        private java.util.List<String> conditionValues;

        private PreDnsConditions(Builder builder) {
            this.conditionKey = builder.conditionKey;
            this.conditionOperator = builder.conditionOperator;
            this.conditionValues = builder.conditionValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreDnsConditions create() {
            return builder().build();
        }

        /**
         * @return conditionKey
         */
        public String getConditionKey() {
            return this.conditionKey;
        }

        /**
         * @return conditionOperator
         */
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        /**
         * @return conditionValues
         */
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

        public static final class Builder {
            private String conditionKey; 
            private String conditionOperator; 
            private java.util.List<String> conditionValues; 

            private Builder() {
            } 

            private Builder(PreDnsConditions model) {
                this.conditionKey = model.conditionKey;
                this.conditionOperator = model.conditionOperator;
                this.conditionValues = model.conditionValues;
            } 

            /**
             * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
             * <ul>
             * <li><p><strong>request:SourceIp</strong>: the source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: the destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: the URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: the HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: the User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: the Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: the HTTP request header. Used with string operators. Supported in the PreRequest phase. When used, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: the request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>request:DestinationDomain</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>StringEquals</p>
             */
            public Builder conditionOperator(String conditionOperator) {
                this.conditionOperator = conditionOperator;
                return this;
            }

            /**
             * <p>The list of condition values.</p>
             */
            public Builder conditionValues(java.util.List<String> conditionValues) {
                this.conditionValues = conditionValues;
                return this;
            }

            public PreDnsConditions build() {
                return new PreDnsConditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class PreDns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        private java.util.List<PreDnsConditions> conditions;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleId")
        private String egressProxyRuleId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        private PreDns(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.egressProxyRuleId = builder.egressProxyRuleId;
            this.egressProxyRuleName = builder.egressProxyRuleName;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreDns create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return conditions
         */
        public java.util.List<PreDnsConditions> getConditions() {
            return this.conditions;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return egressProxyRuleId
         */
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        /**
         * @return egressProxyRuleName
         */
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private String action; 
            private java.util.List<PreDnsConditions> conditions; 
            private String createTime; 
            private String description; 
            private String egressProxyRuleId; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PreDns model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.createTime = model.createTime;
                this.description = model.description;
                this.egressProxyRuleId = model.egressProxyRuleId;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
             * </li>
             * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
             */
            public Builder conditions(java.util.List<PreDnsConditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-08-19T03:34:29Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress proxy rule.</p>
             * 
             * <strong>example:</strong>
             * <p>epr-gw80bb6a91dbb775****</p>
             */
            public Builder egressProxyRuleId(String egressProxyRuleId) {
                this.egressProxyRuleId = egressProxyRuleId;
                return this;
            }

            /**
             * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress proxy rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Rule priorities must be unique within the same phase of a rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public PreDns build() {
                return new PreDns(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class PreRequestConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        private java.util.List<String> conditionValues;

        private PreRequestConditions(Builder builder) {
            this.conditionKey = builder.conditionKey;
            this.conditionOperator = builder.conditionOperator;
            this.conditionValues = builder.conditionValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreRequestConditions create() {
            return builder().build();
        }

        /**
         * @return conditionKey
         */
        public String getConditionKey() {
            return this.conditionKey;
        }

        /**
         * @return conditionOperator
         */
        public String getConditionOperator() {
            return this.conditionOperator;
        }

        /**
         * @return conditionValues
         */
        public java.util.List<String> getConditionValues() {
            return this.conditionValues;
        }

        public static final class Builder {
            private String conditionKey; 
            private String conditionOperator; 
            private java.util.List<String> conditionValues; 

            private Builder() {
            } 

            private Builder(PreRequestConditions model) {
                this.conditionKey = model.conditionKey;
                this.conditionOperator = model.conditionOperator;
                this.conditionValues = model.conditionValues;
            } 

            /**
             * <p>The key of the matching condition. The value must match the effective phase of the rule and be used with the corresponding category of operator (ConditionOperator). Valid values:</p>
             * <ul>
             * <li><p><strong>request:SourceIp</strong>: the source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: the destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: the URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: the HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: the User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: the Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: the HTTP request header. Used with string operators. Supported in the PreRequest phase. When used, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: the request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>request:DestinationDomain</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. Must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: string inequality.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string equality.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string inequality.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix mismatch.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: string regular expression mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard mismatch.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>StringEquals</p>
             */
            public Builder conditionOperator(String conditionOperator) {
                this.conditionOperator = conditionOperator;
                return this;
            }

            /**
             * <p>The list of condition values.</p>
             */
            public Builder conditionValues(java.util.List<String> conditionValues) {
                this.conditionValues = conditionValues;
                return this;
            }

            public PreRequestConditions build() {
                return new PreRequestConditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class PreRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        private java.util.List<PreRequestConditions> conditions;

        @com.aliyun.core.annotation.NameInMap("CreateTime")
        private String createTime;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleId")
        private String egressProxyRuleId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        private PreRequest(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.createTime = builder.createTime;
            this.description = builder.description;
            this.egressProxyRuleId = builder.egressProxyRuleId;
            this.egressProxyRuleName = builder.egressProxyRuleName;
            this.priority = builder.priority;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static PreRequest create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return conditions
         */
        public java.util.List<PreRequestConditions> getConditions() {
            return this.conditions;
        }

        /**
         * @return createTime
         */
        public String getCreateTime() {
            return this.createTime;
        }

        /**
         * @return description
         */
        public String getDescription() {
            return this.description;
        }

        /**
         * @return egressProxyRuleId
         */
        public String getEgressProxyRuleId() {
            return this.egressProxyRuleId;
        }

        /**
         * @return egressProxyRuleName
         */
        public String getEgressProxyRuleName() {
            return this.egressProxyRuleName;
        }

        /**
         * @return priority
         */
        public Integer getPriority() {
            return this.priority;
        }

        public static final class Builder {
            private String action; 
            private java.util.List<PreRequestConditions> conditions; 
            private String createTime; 
            private String description; 
            private String egressProxyRuleId; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PreRequest model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.createTime = model.createTime;
                this.description = model.description;
                this.egressProxyRuleId = model.egressProxyRuleId;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic that matches the rule to pass through.</p>
             * </li>
             * <li><p><strong>Deny</strong>: denies the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator must be unique within the same rule.</p>
             */
            public Builder conditions(java.util.List<PreRequestConditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The time when the egress proxy rule was created. The time is displayed in UTC in the yyyy-MM-ddTHH:mm:ssZ format.</p>
             * 
             * <strong>example:</strong>
             * <p>2024-12-20T15:58:33Z</p>
             */
            public Builder createTime(String createTime) {
                this.createTime = createTime;
                return this;
            }

            /**
             * <p>The description of the egress proxy rule. The description must be 2 to 256 characters in length, and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The ID of the egress proxy rule.</p>
             * 
             * <strong>example:</strong>
             * <p>epr-gw80bb6a91dbb775****</p>
             */
            public Builder egressProxyRuleId(String egressProxyRuleId) {
                this.egressProxyRuleId = egressProxyRuleId;
                return this;
            }

            /**
             * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length, and must start with a letter or a Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress proxy rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Rule priorities must be unique within the same phase of a rule group.</p>
             * 
             * <strong>example:</strong>
             * <p>2</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            public PreRequest build() {
                return new PreRequest(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class EgressProxyRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("PostResponse")
        private java.util.List<PostResponse> postResponse;

        @com.aliyun.core.annotation.NameInMap("PreDns")
        private java.util.List<PreDns> preDns;

        @com.aliyun.core.annotation.NameInMap("PreRequest")
        private java.util.List<PreRequest> preRequest;

        private EgressProxyRules(Builder builder) {
            this.postResponse = builder.postResponse;
            this.preDns = builder.preDns;
            this.preRequest = builder.preRequest;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyRules create() {
            return builder().build();
        }

        /**
         * @return postResponse
         */
        public java.util.List<PostResponse> getPostResponse() {
            return this.postResponse;
        }

        /**
         * @return preDns
         */
        public java.util.List<PreDns> getPreDns() {
            return this.preDns;
        }

        /**
         * @return preRequest
         */
        public java.util.List<PreRequest> getPreRequest() {
            return this.preRequest;
        }

        public static final class Builder {
            private java.util.List<PostResponse> postResponse; 
            private java.util.List<PreDns> preDns; 
            private java.util.List<PreRequest> preRequest; 

            private Builder() {
            } 

            private Builder(EgressProxyRules model) {
                this.postResponse = model.postResponse;
                this.preDns = model.preDns;
                this.preRequest = model.preRequest;
            } 

            /**
             * <p>The list of rules for the PostResponse stage (after the response is returned).</p>
             */
            public Builder postResponse(java.util.List<PostResponse> postResponse) {
                this.postResponse = postResponse;
                return this;
            }

            /**
             * <p>The list of rules in the PreDns phase (before DNS resolution).</p>
             */
            public Builder preDns(java.util.List<PreDns> preDns) {
                this.preDns = preDns;
                return this;
            }

            /**
             * <p>The list of rules in the PreRequest phase (before request forwarding).</p>
             */
            public Builder preRequest(java.util.List<PreRequest> preRequest) {
                this.preRequest = preRequest;
                return this;
            }

            public EgressProxyRules build() {
                return new EgressProxyRules(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class UpstreamProxies extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("EgressProxyUpstreamId")
        private String egressProxyUpstreamId;

        private UpstreamProxies(Builder builder) {
            this.egressProxyUpstreamId = builder.egressProxyUpstreamId;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static UpstreamProxies create() {
            return builder().build();
        }

        /**
         * @return egressProxyUpstreamId
         */
        public String getEgressProxyUpstreamId() {
            return this.egressProxyUpstreamId;
        }

        public static final class Builder {
            private String egressProxyUpstreamId; 

            private Builder() {
            } 

            private Builder(UpstreamProxies model) {
                this.egressProxyUpstreamId = model.egressProxyUpstreamId;
            } 

            /**
             * <p>The ID of the upstream proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>epus-bp1ab2cd3ef4gh****</p>
             */
            public Builder egressProxyUpstreamId(String egressProxyUpstreamId) {
                this.egressProxyUpstreamId = egressProxyUpstreamId;
                return this;
            }

            public UpstreamProxies build() {
                return new UpstreamProxies(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class ForwardPolicy extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Mode")
        private String mode;

        @com.aliyun.core.annotation.NameInMap("UpstreamProxies")
        private java.util.List<UpstreamProxies> upstreamProxies;

        private ForwardPolicy(Builder builder) {
            this.mode = builder.mode;
            this.upstreamProxies = builder.upstreamProxies;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ForwardPolicy create() {
            return builder().build();
        }

        /**
         * @return mode
         */
        public String getMode() {
            return this.mode;
        }

        /**
         * @return upstreamProxies
         */
        public java.util.List<UpstreamProxies> getUpstreamProxies() {
            return this.upstreamProxies;
        }

        public static final class Builder {
            private String mode; 
            private java.util.List<UpstreamProxies> upstreamProxies; 

            private Builder() {
            } 

            private Builder(ForwardPolicy model) {
                this.mode = model.mode;
                this.upstreamProxies = model.upstreamProxies;
            } 

            /**
             * <p>The forwarding mode. Valid values:</p>
             * <ul>
             * <li>Direct: direct forwarding</li>
             * <li>UpstreamProxy: forwarding through an upstream proxy</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The list of associated upstream proxies.</p>
             */
            public Builder upstreamProxies(java.util.List<UpstreamProxies> upstreamProxies) {
                this.upstreamProxies = upstreamProxies;
                return this;
            }

            public ForwardPolicy build() {
                return new ForwardPolicy(this);
            } 

        } 

    }
    /**
     * 
     * {@link GetEgressProxyRuleGroupAttributeResponseBody} extends {@link TeaModel}
     *
     * <p>GetEgressProxyRuleGroupAttributeResponseBody</p>
     */
    public static class Tags extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tags(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tags create() {
            return builder().build();
        }

        /**
         * @return key
         */
        public String getKey() {
            return this.key;
        }

        /**
         * @return value
         */
        public String getValue() {
            return this.value;
        }

        public static final class Builder {
            private String key; 
            private String value; 

            private Builder() {
            } 

            private Builder(Tags model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. The key can be up to 128 characters in length and cannot start with <code>aliyun</code> or <code>acs:</code>. It cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. The value can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tags build() {
                return new Tags(this);
            } 

        } 

    }
}
