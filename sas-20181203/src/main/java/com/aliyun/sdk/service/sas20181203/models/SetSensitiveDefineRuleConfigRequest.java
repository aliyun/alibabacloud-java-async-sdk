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
 * {@link SetSensitiveDefineRuleConfigRequest} extends {@link RequestModel}
 *
 * <p>SetSensitiveDefineRuleConfigRequest</p>
 */
public class SetSensitiveDefineRuleConfigRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Config")
    private String config;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableNewRule")
    private Integer enableNewRule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceDirectoryAccountId")
    private Long resourceDirectoryAccountId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Source")
    private String source;

    private SetSensitiveDefineRuleConfigRequest(Builder builder) {
        super(builder);
        this.config = builder.config;
        this.enableNewRule = builder.enableNewRule;
        this.resourceDirectoryAccountId = builder.resourceDirectoryAccountId;
        this.source = builder.source;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetSensitiveDefineRuleConfigRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return config
     */
    public String getConfig() {
        return this.config;
    }

    /**
     * @return enableNewRule
     */
    public Integer getEnableNewRule() {
        return this.enableNewRule;
    }

    /**
     * @return resourceDirectoryAccountId
     */
    public Long getResourceDirectoryAccountId() {
        return this.resourceDirectoryAccountId;
    }

    /**
     * @return source
     */
    public String getSource() {
        return this.source;
    }

    public static final class Builder extends Request.Builder<SetSensitiveDefineRuleConfigRequest, Builder> {
        private String config; 
        private Integer enableNewRule; 
        private Long resourceDirectoryAccountId; 
        private String source; 

        private Builder() {
            super();
        } 

        private Builder(SetSensitiveDefineRuleConfigRequest request) {
            super(request);
            this.config = request.config;
            this.enableNewRule = request.enableNewRule;
            this.resourceDirectoryAccountId = request.resourceDirectoryAccountId;
            this.source = request.source;
        } 

        /**
         * <p>The custom rule configuration. The key can be set to the following values:</p>
         * <ul>
         * <li><strong>classKey</strong>: the keyword of the check item category.</li>
         * <li><strong>ruleList</strong>: the keyword of the rule.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>[{&quot;classKey&quot;: &quot;password&quot;, &quot;ruleList&quot;: [&quot;huaweicloud_ak&quot;, &quot;ak_leak&quot;]}]</p>
         */
        public Builder config(String config) {
            this.putQueryParameter("Config", config);
            this.config = config;
            return this;
        }

        /**
         * <p>Specifies whether to enable automatic checks for new rules. This parameter takes effect only for agentless checks. Valid values:</p>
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
        public Builder enableNewRule(Integer enableNewRule) {
            this.putQueryParameter("EnableNewRule", enableNewRule);
            this.enableNewRule = enableNewRule;
            return this;
        }

        /**
         * <p>The ID of the member accounts in the resource folder (Alibaba Cloud account).</p>
         * <blockquote>
         * <p>You can invoke the <a href="~~DescribeMonitorAccounts~~">DescribeMonitorAccounts</a> operation to obtain this parameter.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>127608589417****</p>
         */
        public Builder resourceDirectoryAccountId(Long resourceDirectoryAccountId) {
            this.putQueryParameter("ResourceDirectoryAccountId", resourceDirectoryAccountId);
            this.resourceDirectoryAccountId = resourceDirectoryAccountId;
            return this;
        }

        /**
         * <p>The source of the sensitive file check item. Valid values:</p>
         * <ul>
         * <li><strong>image</strong>: image.</li>
         * <li><strong>agentless</strong>: agentless.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>agentless</p>
         */
        public Builder source(String source) {
            this.putQueryParameter("Source", source);
            this.source = source;
            return this;
        }

        @Override
        public SetSensitiveDefineRuleConfigRequest build() {
            return new SetSensitiveDefineRuleConfigRequest(this);
        } 

    } 

}
