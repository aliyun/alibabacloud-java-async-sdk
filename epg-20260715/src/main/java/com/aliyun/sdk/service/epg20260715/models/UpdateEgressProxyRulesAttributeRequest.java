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
 * {@link UpdateEgressProxyRulesAttributeRequest} extends {@link RequestModel}
 *
 * <p>UpdateEgressProxyRulesAttributeRequest</p>
 */
public class UpdateEgressProxyRulesAttributeRequest extends Request {
    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRuleGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String egressProxyRuleGroupId;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("EgressProxyRules")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.List<EgressProxyRules> egressProxyRules;

    private UpdateEgressProxyRulesAttributeRequest(Builder builder) {
        super(builder);
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.egressProxyRuleGroupId = builder.egressProxyRuleGroupId;
        this.egressProxyRules = builder.egressProxyRules;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static UpdateEgressProxyRulesAttributeRequest create() {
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
     * @return dryRun
     */
    public Boolean getDryRun() {
        return this.dryRun;
    }

    /**
     * @return egressProxyRuleGroupId
     */
    public String getEgressProxyRuleGroupId() {
        return this.egressProxyRuleGroupId;
    }

    /**
     * @return egressProxyRules
     */
    public java.util.List<EgressProxyRules> getEgressProxyRules() {
        return this.egressProxyRules;
    }

    public static final class Builder extends Request.Builder<UpdateEgressProxyRulesAttributeRequest, Builder> {
        private String clientToken; 
        private Boolean dryRun; 
        private String egressProxyRuleGroupId; 
        private java.util.List<EgressProxyRules> egressProxyRules; 

        private Builder() {
            super();
        } 

        private Builder(UpdateEgressProxyRulesAttributeRequest request) {
            super(request);
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.egressProxyRuleGroupId = request.egressProxyRuleGroupId;
            this.egressProxyRules = request.egressProxyRules;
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
         * <p>Specifies whether to perform only a dry run on the request. Valid values:</p>
         * <ul>
         * <li><p><strong>true</strong>: performs a dry run and does not update the rules. The system checks whether required parameters are specified, the request format is valid, and the service limits are met. If the request fails the dry run, an error message is returned. If the request passes the dry run, the DryRunOperation error code is returned.</p>
         * </li>
         * <li><p><strong>false</strong> (default): performs a normal request. If the request passes the dry run, an HTTP 2xx status code is returned and the operation is performed.</p>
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
         * <p>The ID of the egress rule group.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>eprg-gw80bb6a95380edb****</p>
         */
        public Builder egressProxyRuleGroupId(String egressProxyRuleGroupId) {
            this.putBodyParameter("EgressProxyRuleGroupId", egressProxyRuleGroupId);
            this.egressProxyRuleGroupId = egressProxyRuleGroupId;
            return this;
        }

        /**
         * <p>The list of egress proxy rules.</p>
         * <p>This parameter is required.</p>
         */
        public Builder egressProxyRules(java.util.List<EgressProxyRules> egressProxyRules) {
            this.putBodyParameter("EgressProxyRules", egressProxyRules);
            this.egressProxyRules = egressProxyRules;
            return this;
        }

        @Override
        public UpdateEgressProxyRulesAttributeRequest build() {
            return new UpdateEgressProxyRulesAttributeRequest(this);
        } 

    } 

    /**
     * 
     * {@link UpdateEgressProxyRulesAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRulesAttributeRequest</p>
     */
    public static class AddConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> conditionValues;

        private AddConditions(Builder builder) {
            this.conditionKey = builder.conditionKey;
            this.conditionOperator = builder.conditionOperator;
            this.conditionValues = builder.conditionValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static AddConditions create() {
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

            private Builder(AddConditions model) {
                this.conditionKey = model.conditionKey;
                this.conditionOperator = model.conditionOperator;
                this.conditionValues = model.conditionValues;
            } 

            /**
             * <p>The key of the match condition. The value must match the effective phase of the rule and be used with the corresponding category of operator. Valid values:</p>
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
             * <p>The operator of the match condition. Must be used with a condition key. Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: exact string match.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: string not equal.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string match.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string not equal.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: string prefix not match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix not match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: string suffix not match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix not match.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: string regular expression not match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard not match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard not match.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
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

            public AddConditions build() {
                return new AddConditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyRulesAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRulesAttributeRequest</p>
     */
    public static class RemoveConditions extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("ConditionKey")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionKey;

        @com.aliyun.core.annotation.NameInMap("ConditionOperator")
        @com.aliyun.core.annotation.Validation(required = true)
        private String conditionOperator;

        @com.aliyun.core.annotation.NameInMap("ConditionValues")
        @com.aliyun.core.annotation.Validation(required = true)
        private java.util.List<String> conditionValues;

        private RemoveConditions(Builder builder) {
            this.conditionKey = builder.conditionKey;
            this.conditionOperator = builder.conditionOperator;
            this.conditionValues = builder.conditionValues;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static RemoveConditions create() {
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

            private Builder(RemoveConditions model) {
                this.conditionKey = model.conditionKey;
                this.conditionOperator = model.conditionOperator;
                this.conditionValues = model.conditionValues;
            } 

            /**
             * <p>The key of the match condition. The value must match the effective phase of the rule and be used with the corresponding category of operator. Valid values:</p>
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
             * <p>The operator of the match condition. Must be used with a condition key. Valid values:</p>
             * <ul>
             * <li><p><strong>StringEquals</strong>: exact string match.</p>
             * </li>
             * <li><p><strong>StringNotEquals</strong>: string not equal.</p>
             * </li>
             * <li><p><strong>StringEqualsIgnoreCase</strong>: case-insensitive exact string match.</p>
             * </li>
             * <li><p><strong>StringNotEqualsIgnoreCase</strong>: case-insensitive string not equal.</p>
             * </li>
             * <li><p><strong>StringPrefixMatch</strong>: string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixMatchIgnoreCase</strong>: case-insensitive string prefix match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatch</strong>: string prefix not match.</p>
             * </li>
             * <li><p><strong>StringPrefixNotMatchIgnoreCase</strong>: case-insensitive string prefix not match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatch</strong>: string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixMatchIgnoreCase</strong>: case-insensitive string suffix match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatch</strong>: string suffix not match.</p>
             * </li>
             * <li><p><strong>StringSuffixNotMatchIgnoreCase</strong>: case-insensitive string suffix not match.</p>
             * </li>
             * <li><p><strong>StringRegexMatch</strong>: string regular expression match.</p>
             * </li>
             * <li><p><strong>StringRegexNotMatch</strong>: string regular expression not match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatch</strong>: string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardMatchIgnoreCase</strong>: case-insensitive string wildcard match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatch</strong>: string wildcard not match.</p>
             * </li>
             * <li><p><strong>StringWildcardNotMatchIgnoreCase</strong>: case-insensitive string wildcard not match.</p>
             * </li>
             * <li><p><strong>IpAddress</strong>: the source IP address belongs to the specified IP address or CIDR block.</p>
             * </li>
             * <li><p><strong>NotIpAddress</strong>: the source IP address does not belong to the specified IP address or CIDR block.</p>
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

            public RemoveConditions build() {
                return new RemoveConditions(this);
            } 

        } 

    }
    /**
     * 
     * {@link UpdateEgressProxyRulesAttributeRequest} extends {@link TeaModel}
     *
     * <p>UpdateEgressProxyRulesAttributeRequest</p>
     */
    public static class EgressProxyRules extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("Action")
        private String action;

        @com.aliyun.core.annotation.NameInMap("AddConditions")
        private java.util.List<AddConditions> addConditions;

        @com.aliyun.core.annotation.NameInMap("Description")
        private String description;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleId")
        @com.aliyun.core.annotation.Validation(required = true)
        private String egressProxyRuleId;

        @com.aliyun.core.annotation.NameInMap("EgressProxyRuleName")
        private String egressProxyRuleName;

        @com.aliyun.core.annotation.NameInMap("Priority")
        private Integer priority;

        @com.aliyun.core.annotation.NameInMap("RemoveConditions")
        private java.util.List<RemoveConditions> removeConditions;

        private EgressProxyRules(Builder builder) {
            this.action = builder.action;
            this.addConditions = builder.addConditions;
            this.description = builder.description;
            this.egressProxyRuleId = builder.egressProxyRuleId;
            this.egressProxyRuleName = builder.egressProxyRuleName;
            this.priority = builder.priority;
            this.removeConditions = builder.removeConditions;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static EgressProxyRules create() {
            return builder().build();
        }

        /**
         * @return action
         */
        public String getAction() {
            return this.action;
        }

        /**
         * @return addConditions
         */
        public java.util.List<AddConditions> getAddConditions() {
            return this.addConditions;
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

        /**
         * @return removeConditions
         */
        public java.util.List<RemoveConditions> getRemoveConditions() {
            return this.removeConditions;
        }

        public static final class Builder {
            private String action; 
            private java.util.List<AddConditions> addConditions; 
            private String description; 
            private String egressProxyRuleId; 
            private String egressProxyRuleName; 
            private Integer priority; 
            private java.util.List<RemoveConditions> removeConditions; 

            private Builder() {
            } 

            private Builder(EgressProxyRules model) {
                this.action = model.action;
                this.addConditions = model.addConditions;
                this.description = model.description;
                this.egressProxyRuleId = model.egressProxyRuleId;
                this.egressProxyRuleName = model.egressProxyRuleName;
                this.priority = model.priority;
                this.removeConditions = model.removeConditions;
            } 

            /**
             * <p>The action to perform on the matched traffic after the rule is hit. Valid values:</p>
             * <ul>
             * <li><p><strong>Allow</strong>: allows the traffic that matches the rule.</p>
             * </li>
             * <li><p><strong>Deny</strong>: blocks the traffic that matches the rule.</p>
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
             * <p>The list of match conditions added to the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues).</p>
             */
            public Builder addConditions(java.util.List<AddConditions> addConditions) {
                this.addConditions = addConditions;
                return this;
            }

            /**
             * <p>The description of the egress proxy rule.
             * The description must be 2 to 256 characters in length. It can contain Chinese characters, letters, digits, hyphens (-), forward slashes (/), periods (.), and underscores (_).</p>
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
             * <p>This parameter is required.</p>
             * 
             * <strong>example:</strong>
             * <p>epr-gw80bb6a91dbb775****</p>
             */
            public Builder egressProxyRuleId(String egressProxyRuleId) {
                this.egressProxyRuleId = egressProxyRuleId;
                return this;
            }

            /**
             * <p>The name of the egress proxy rule. The name must be 2 to 128 characters in length. It must start with a letter or a Chinese character and can contain digits, periods (.), underscores (_), and hyphens (-).</p>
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
             * <p>10</p>
             */
            public Builder priority(Integer priority) {
                this.priority = priority;
                return this;
            }

            /**
             * <p>The list of match conditions removed from the rule. Each condition consists of a condition key (ConditionKey), an operator (ConditionOperator), and condition values (ConditionValues).</p>
             */
            public Builder removeConditions(java.util.List<RemoveConditions> removeConditions) {
                this.removeConditions = removeConditions;
                return this;
            }

            public EgressProxyRules build() {
                return new EgressProxyRules(this);
            } 

        } 

    }
}
