// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.agentloop20260520.models;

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
 * {@link AuditRuleConfig} extends {@link TeaModel}
 *
 * <p>AuditRuleConfig</p>
 */
public class AuditRuleConfig extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("enabled")
    @com.aliyun.core.annotation.Validation(required = true)
    private Boolean enabled;

    @com.aliyun.core.annotation.NameInMap("id")
    @com.aliyun.core.annotation.Validation(required = true)
    private String id;

    @com.aliyun.core.annotation.NameInMap("name")
    @com.aliyun.core.annotation.Validation(required = true)
    private String name;

    @com.aliyun.core.annotation.NameInMap("revision")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long revision;

    @com.aliyun.core.annotation.NameInMap("ruleGroup")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleGroup;

    @com.aliyun.core.annotation.NameInMap("ruleJson")
    @com.aliyun.core.annotation.Validation(required = true)
    private java.util.Map<String, ?> ruleJson;

    @com.aliyun.core.annotation.NameInMap("ruleKind")
    @com.aliyun.core.annotation.Validation(required = true)
    private String ruleKind;

    private AuditRuleConfig(Builder builder) {
        this.enabled = builder.enabled;
        this.id = builder.id;
        this.name = builder.name;
        this.revision = builder.revision;
        this.ruleGroup = builder.ruleGroup;
        this.ruleJson = builder.ruleJson;
        this.ruleKind = builder.ruleKind;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AuditRuleConfig create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return enabled
     */
    public Boolean getEnabled() {
        return this.enabled;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return name
     */
    public String getName() {
        return this.name;
    }

    /**
     * @return revision
     */
    public Long getRevision() {
        return this.revision;
    }

    /**
     * @return ruleGroup
     */
    public String getRuleGroup() {
        return this.ruleGroup;
    }

    /**
     * @return ruleJson
     */
    public java.util.Map<String, ?> getRuleJson() {
        return this.ruleJson;
    }

    /**
     * @return ruleKind
     */
    public String getRuleKind() {
        return this.ruleKind;
    }

    public static final class Builder {
        private Boolean enabled; 
        private String id; 
        private String name; 
        private Long revision; 
        private String ruleGroup; 
        private java.util.Map<String, ?> ruleJson; 
        private String ruleKind; 

        private Builder() {
        } 

        private Builder(AuditRuleConfig model) {
            this.enabled = model.enabled;
            this.id = model.id;
            this.name = model.name;
            this.revision = model.revision;
            this.ruleGroup = model.ruleGroup;
            this.ruleJson = model.ruleJson;
            this.ruleKind = model.ruleKind;
        } 

        /**
         * <p>Specifies whether the entire policy is enabled. When disabled, the specific configuration is retained.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * <p>The unique and stable business identifier within the workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>instruction_risk_detection</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The display name, which must be 1 to 80 characters in length. The names of built-in policies are provided by the folder.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Command risk detection</p>
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * <p>The version number maintained by the server. The value is 0 for unsaved built-in policies.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder revision(Long revision) {
            this.revision = revision;
            return this;
        }

        /**
         * <p>The display group of the policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>InstructionSecurity</p>
         */
        public Builder ruleGroup(String ruleGroup) {
            this.ruleGroup = ruleGroup;
            return this;
        }

        /**
         * <p>The open JSON object. Member names, nested structures, and business validations are defined by the corresponding policy module, and the API transmits them based on the original hierarchy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;sources&quot;:[&quot;user_input&quot;,&quot;tool_result&quot;]}</p>
         */
        public Builder ruleJson(java.util.Map<String, ?> ruleJson) {
            this.ruleJson = ruleJson;
            return this;
        }

        /**
         * <p>The policy type returned by the server. Valid values: builtIn: built-in policy, custom: custom policy.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>builtIn</p>
         */
        public Builder ruleKind(String ruleKind) {
            this.ruleKind = ruleKind;
            return this;
        }

        public AuditRuleConfig build() {
            return new AuditRuleConfig(this);
        } 

    } 

}
