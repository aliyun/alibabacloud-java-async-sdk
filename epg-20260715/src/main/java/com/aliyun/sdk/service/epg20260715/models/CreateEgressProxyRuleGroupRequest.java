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
 * {@link CreateEgressProxyRuleGroupRequest} extends {@link RequestModel}
 *
 * <p>CreateEgressProxyRuleGroupRequest</p>
 */
public class CreateEgressProxyRuleGroupRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Description")
    private String description;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyIpPoolId")
    private String egressProxyIpPoolId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressProxyRuleGroupName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRules")
    private EgressProxyRules egressProxyRules;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ForwardPolicy")
    private ForwardPolicy forwardPolicy;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("Tag")
    private java.util.List<Tag> tag;

    private CreateEgressProxyRuleGroupRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.description = builder.description;
        this.dryRun = builder.dryRun;
        this.egressProxyIpPoolId = builder.egressProxyIpPoolId;
        this.egressProxyRuleGroupName = builder.egressProxyRuleGroupName;
        this.egressProxyRules = builder.egressProxyRules;
        this.forwardPolicy = builder.forwardPolicy;
        this.resourceGroupId = builder.resourceGroupId;
        this.tag = builder.tag;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateEgressProxyRuleGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return clientToken
     */
    public String getClientToken() {
        return this.clientToken;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return egressProxyIpPoolId
     */
    public String getEgressProxyIpPoolId() {
        return this.egressProxyIpPoolId;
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
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return tag
     */
    public java.util.List<Tag> getTag() {
        return this.tag;
    }

    public static final class Builder extends Request.Builder<CreateEgressProxyRuleGroupRequest, Builder> {
        private String clientToken; 
        private String description; 
        private Boolean dryRun; 
        private String egressProxyIpPoolId; 
        private String egressProxyRuleGroupName; 
        private EgressProxyRules egressProxyRules; 
        private ForwardPolicy forwardPolicy; 
        private String resourceGroupId; 
        private java.util.List<Tag> tag; 

        private Builder() {
            super();
        } 

        private Builder(CreateEgressProxyRuleGroupRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.description = request.description;
            this.dryRun = request.dryRun;
            this.egressProxyIpPoolId = request.egressProxyIpPoolId;
            this.egressProxyRuleGroupName = request.egressProxyRuleGroupName;
            this.egressProxyRules = request.egressProxyRules;
            this.forwardPolicy = request.forwardPolicy;
            this.resourceGroupId = request.resourceGroupId;
            this.tag = request.tag;
        } 

        /**
         * <p>The client token that is used to ensure the idempotence of the request.</p>
         * <p>You can use the client to generate the value, but you must ensure that it is unique among different requests. The ClientToken parameter can contain only ASCII characters.</p>
         * <blockquote>
         * <p>Note If you do not specify this parameter, the system automatically uses the RequestId of the API request as the ClientToken. The RequestId of each API request is different.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>5A2CFF0E-5718-45B5-9D4D-70B******</p>
         */
        public Builder clientToken(String clientToken) {
            this.putBodyParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>The description of the egress rule group. It must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder description(String description) {
            this.putBodyParameter("Description", description);
            this.description = description;
            return this;
        }

        /**
         * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: The system checks the request without creating the rule group. The system checks whether the required parameters are specified, the request format, and the service limits. If the request fails the check, the corresponding error is returned. If the request passes the check, the DryRunOperation error code is returned.</p>
         * </li>
         * <li><p><strong>false</strong> (default): The system sends a normal request. If the request passes the check, an HTTP 2xx status code is returned and the operation is performed.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>true</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putBodyParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>The ID of the egress IP address pool associated with the egress rule group.</p>
         * 
         * <strong>example:</strong>
         * <p>eppool-gw80d96a96ca0b00****</p>
         */
        public Builder egressProxyIpPoolId(String egressProxyIpPoolId) {
            this.putBodyParameter("EgressProxyIpPoolId", egressProxyIpPoolId);
            this.egressProxyIpPoolId = egressProxyIpPoolId;
            return this;
        }

        /**
         * <p>The name of the egress rule group. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>testEpg</p>
         */
        public Builder egressProxyRuleGroupName(String egressProxyRuleGroupName) {
            this.putBodyParameter("EgressProxyRuleGroupName", egressProxyRuleGroupName);
            this.egressProxyRuleGroupName = egressProxyRuleGroupName;
            return this;
        }

        /**
         * <p>The list of egress rules grouped by effective phase (PreDns, PreRequest, and PostResponse).</p>
         */
        public Builder egressProxyRules(EgressProxyRules egressProxyRules) {
            this.putBodyParameter("EgressProxyRules", egressProxyRules);
            this.egressProxyRules = egressProxyRules;
            return this;
        }

        /**
         * <p>The forwarding policy.</p>
         */
        public Builder forwardPolicy(ForwardPolicy forwardPolicy) {
            this.putBodyParameter("ForwardPolicy", forwardPolicy);
            this.forwardPolicy = forwardPolicy;
            return this;
        }

        /**
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-gw80bb6a94f835db****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putBodyParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The list of tags.</p>
         */
        public Builder tag(java.util.List<Tag> tag) {
            this.putBodyParameter("Tag", tag);
            this.tag = tag;
            return this;
        }

        @Override
        public CreateEgressProxyRuleGroupRequest build() {
            return new CreateEgressProxyRuleGroupRequest(this);
        } 

    } 

    /**
     * 
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class Conditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>request:SourceIp</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>IpAddress</p>
             */
            public Builder conditionOperator(String conditionOperator) {
                this.conditionOperator = conditionOperator;
                return this;
            }

            /**
             * <p>The list of condition values.</p>
             * <p>This parameter is required.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class PostResponse extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        @com.aliyun.core.annotation.Validation(required = true)
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<Conditions> conditions;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer priority;

        private PostResponse(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.description = builder.description;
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
         * @return description
         */
        public String getDescription() {
            return this.description;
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
            private String description; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PostResponse model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.description = model.description;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
             * </li>
             * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
             * <p>This parameter is required.</p>
             */
            public Builder conditions(java.util.List<Conditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The description of the egress rule. The value must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class PreDnsConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>request:SourceIp</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>IpAddress</p>
             */
            public Builder conditionOperator(String conditionOperator) {
                this.conditionOperator = conditionOperator;
                return this;
            }

            /**
             * <p>The list of condition values.</p>
             * <p>This parameter is required.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class PreDns extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        @com.aliyun.core.annotation.Validation(required = true)
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<PreDnsConditions> conditions;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer priority;

        private PreDns(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.description = builder.description;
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
         * @return description
         */
        public String getDescription() {
            return this.description;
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
            private String description; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PreDns model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.description = model.description;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
             * </li>
             * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
             * <p>This parameter is required.</p>
             */
            public Builder conditions(java.util.List<PreDnsConditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The description of the egress rule. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
             * <p>This parameter is required.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class PreRequestConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        @com.aliyun.core.annotation.Validation(required = true)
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
             * <li><p><strong>request:SourceIp</strong>: The source IP address of the request. Used with IP address operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:DestinationDomain</strong>: The destination domain name of the request. Used with string operators. Supported in the PreDns and PreRequest phases.</p>
             * </li>
             * <li><p><strong>request:Http:Uri</strong>: The URI of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Method</strong>: The HTTP request method. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:UserAgent</strong>: The User-Agent of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:ContentType</strong>: The Content-Type of the HTTP request. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * <li><p><strong>request:Http:Header</strong>: The HTTP request header. Used with string operators. Supported in the PreRequest phase. When you use this key, append the header name to the key in the format of request:Http:Header/<HeaderName>.</p>
             * </li>
             * <li><p><strong>request:Protocol</strong>: The request protocol. Used with string operators. Supported in the PreRequest phase.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>request:DestinationDomain</p>
             */
            public Builder conditionKey(String conditionKey) {
                this.conditionKey = conditionKey;
                return this;
            }

            /**
             * <p>The operator of the matching condition. It must be used with a condition key (ConditionKey). Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: The string exactly matches.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: The string does not match.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: The string exactly matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: The string does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: The string prefix matches.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: The string prefix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: The string prefix does not match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: The string prefix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: The string suffix matches.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: The string suffix matches regardless of case.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: The string suffix does not match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: The string suffix does not match regardless of case.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: The string matches the regular expression.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: The string does not match the regular expression.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: The string matches the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: The string matches the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: The string does not match the wildcard.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: The string does not match the wildcard regardless of case.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: The source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: The source IP address does not belong to the specified IP address or CIDR block.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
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
             * <p>This parameter is required.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class PreRequest extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        @com.aliyun.core.annotation.Validation(required = true)
        private String action;

        @com.aliyun.core.annotation.NameInMap("Conditions")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<PreRequestConditions> conditions;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        @com.aliyun.core.annotation.Validation(required = true)
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        @com.aliyun.core.annotation.Validation(required = true)
        private Integer priority;

        private PreRequest(Builder builder) {
            this.action = builder.action;
            this.conditions = builder.conditions;
            this.description = builder.description;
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
         * @return description
         */
        public String getDescription() {
            return this.description;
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
            private String description; 
            private String egressProxyRuleName; 
            private Integer priority; 

            private Builder() {
            } 

            private Builder(PreRequest model) {
                this.action = model.action;
                this.conditions = model.conditions;
                this.description = model.description;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: Allows the traffic that matches the rule.</p>
             * </li>
             * <li><p><strong>Deny</strong>: Blocks the traffic that matches the rule.</p>
             * </li>
             * </ul>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>Allow</p>
             */
            public Builder action(String action) {
                this.action = action;
                return this;
            }

            /**
             * <p>The list of matching conditions for the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues). The combination of a condition key and an operator cannot be duplicated within the same rule.</p>
             * <p>This parameter is required.</p>
             */
            public Builder conditions(java.util.List<PreRequestConditions> conditions) {
                this.conditions = conditions;
                return this;
            }

            /**
             * <p>The description of the egress rule. The description must be 2 to 256 characters in length and can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder description(String description) {
                this.description = description;
                return this;
            }

            /**
             * <p>The name of the egress rule. The name must be 2 to 128 characters in length, and must start with a letter or Chinese character. It can contain digits, periods (.), underscores (_), and hyphens (-).</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>testEpg</p>
             */
            public Builder egressProxyRuleName(String egressProxyRuleName) {
                this.egressProxyRuleName = egressProxyRuleName;
                return this;
            }

            /**
             * <p>The priority of the egress rule within its phase. Valid values: 1 to 1000. A smaller value indicates a higher priority. Within the same phase of a rule group, the priority of rules cannot be duplicated.</p>
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>1</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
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
             * <p>The list of rules for the PostResponse phase (after the response is returned).</p>
             */
            public Builder postResponse(java.util.List<PostResponse> postResponse) {
                this.postResponse = postResponse;
                return this;
            }

            /**
             * <p>The list of rules for the PreDns phase (before DNS resolution).</p>
             */
            public Builder preDns(java.util.List<PreDns> preDns) {
                this.preDns = preDns;
                return this;
            }

            /**
             * <p>The list of rules for the PreRequest stage (before request forwarding).</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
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
             * <p>The ID of the upstream proxy. When UpstreamProxies is specified, this ID must be provided for each list item.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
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
             * <p>Required when ForwardPolicy is specified. Direct indicates direct forwarding, and UpstreamProxy indicates forwarding through an upstream proxy.</p>
             * 
             * <strong>example:</strong>
             * <p>Direct</p>
             */
            public Builder mode(String mode) {
                this.mode = mode;
                return this;
            }

            /**
             * <p>The list of associated upstream proxies. This parameter is required when Mode is set to UpstreamProxy and must not be specified when Mode is set to Direct.</p>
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
     * {@link CreateEgressProxyRuleGroupRequest} extends {@link TeaModel}
     *
     * <p>CreateEgressProxyRuleGroupRequest</p>
     */
    public static class Tag extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Key")
        private String key;

        @com.aliyun.core.annotation.NameInMap("Value")
        private String value;

        private Tag(Builder builder) {
            this.key = builder.key;
            this.value = builder.value;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Tag create() {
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

            private Builder(Tag model) {
                this.key = model.key;
                this.value = model.value;
            } 

            /**
             * <p>The tag key. It can be up to 128 characters in length, cannot start with <code>aliyun</code> or <code>acs:</code>, and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testKey</p>
             */
            public Builder key(String key) {
                this.key = key;
                return this;
            }

            /**
             * <p>The tag value. It can be up to 256 characters in length and cannot contain <code>http://</code> or <code>https://</code>.</p>
             * 
             * <strong>example:</strong>
             * <p>testValue</p>
             */
            public Builder value(String value) {
                this.value = value;
                return this;
            }

            public Tag build() {
                return new Tag(this);
            } 

        } 

    }
}
