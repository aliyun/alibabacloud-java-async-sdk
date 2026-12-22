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
 * {@link SetDomainRuleGroupRequest} extends {@link RequestModel}
 *
 * <p>SetDomainRuleGroupRequest</p>
 */
public class SetDomainRuleGroupRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domains")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domains;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleGroupId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long ruleGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WafAiStatus")
    private Integer wafAiStatus;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("WafVersion")
    private Long wafVersion;

    private SetDomainRuleGroupRequest(Builder builder) {
        super(builder);
        this.domains = builder.domains;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.ruleGroupId = builder.ruleGroupId;
        this.wafAiStatus = builder.wafAiStatus;
        this.wafVersion = builder.wafVersion;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetDomainRuleGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return domains
     */
    public String getDomains() {
        return this.domains;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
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

    /**
     * @return wafVersion
     */
    public Long getWafVersion() {
        return this.wafVersion;
    }

    public static final class Builder extends Request.Builder<SetDomainRuleGroupRequest, Builder> {
        private String domains; 
        private String instanceId; 
        private String regionId; 
        private String resourceGroupId; 
        private Long ruleGroupId; 
        private Integer wafAiStatus; 
        private Long wafVersion; 

        private Builder() {
            super();
        } 

        private Builder(SetDomainRuleGroupRequest request) {
            super(request);
            this.domains = request.domains;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.ruleGroupId = request.ruleGroupId;
            this.wafAiStatus = request.wafAiStatus;
            this.wafVersion = request.wafVersion;
        } 

        /**
         * <p>The list of domain names for which you want to configure the protection rule group. The value is a string converted from an array.</p>
         * <p>You can configure multiple domain names at a time in the following format: <code>[&quot;&lt;Domain name 1&gt;&quot;,&quot;&lt;Domain name 2&gt;&quot;,...]</code>.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/255880.html">DescribeDomainList</a> operation to query all domain names that are added to WAF.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>[&quot;<a href="http://www.aliyundoc.com%22%5D">www.aliyundoc.com&quot;]</a></p>
         */
        public Builder domains(String domains) {
            this.putQueryParameter("Domains", domains);
            this.domains = domains;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query instance ID of the current WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-tl32ast****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The region where the WAF instance resides. Valid values:</p>
         * <ul>
         * <li><p><strong>cn-hangzhou</strong>: the Chinese mainland.</p>
         * </li>
         * <li><p><strong>ap-southeast-1</strong>: outside the Chinese mainland.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.putQueryParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the website domain name belongs in Resource Management.</p>
         * <p>If you do not specify this parameter, the default resource group is used.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm2pz25js****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The ID of the protection rule group to be applied to the rule protection engine. Valid values:</p>
         * <ul>
         * <li><strong>1011</strong>: the built-in strict rule group of WAF.</li>
         * <li><strong>1012</strong>: the built-in medium rule group of WAF.</li>
         * <li><strong>1013</strong>: the built-in loose rule group of WAF.</li>
         * </ul>
         * <p>In addition to the preceding built-in rule groups, you can also specify the ID of a custom rule group.</p>
         * <blockquote>
         * <p>You can obtain the ID of a custom rule group on the <strong>Protection Rule Group</strong> page in the <a href="https://yundun.console.aliyun.com/?p=wafnext">Web Application Firewall console</a>.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1012</p>
         */
        public Builder ruleGroupId(Long ruleGroupId) {
            this.putQueryParameter("RuleGroupId", ruleGroupId);
            this.ruleGroupId = ruleGroupId;
            return this;
        }

        /**
         * <p>Specifies whether to enable the intelligent rule hosting feature. Valid values:</p>
         * <ul>
         * <li><strong>0</strong>: disables the feature.</li>
         * <li><strong>1</strong>: enables the feature. This is the default value.</li>
         * </ul>
         * <p>Intelligent rule hosting allows WAF to intelligently learn the behavior patterns of historical service traffic, identify protection rules that may cause false positives for normal services, and automatically configure the web intrusion protection whitelist to bypass the corresponding protection rules in specific service protection scenarios. After the risk of false positives is eliminated, the bypassed protection rules are restored.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder wafAiStatus(Integer wafAiStatus) {
            this.putQueryParameter("WafAiStatus", wafAiStatus);
            this.wafAiStatus = wafAiStatus;
            return this;
        }

        /**
         * <p>The version number configured for the current settings to implement optimistic locking.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder wafVersion(Long wafVersion) {
            this.putQueryParameter("WafVersion", wafVersion);
            this.wafVersion = wafVersion;
            return this;
        }

        @Override
        public SetDomainRuleGroupRequest build() {
            return new SetDomainRuleGroupRequest(this);
        } 

    } 

}
