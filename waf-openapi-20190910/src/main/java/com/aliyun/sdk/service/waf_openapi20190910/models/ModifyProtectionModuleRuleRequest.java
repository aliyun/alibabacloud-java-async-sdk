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
 * {@link ModifyProtectionModuleRuleRequest} extends {@link RequestModel}
 *
 * <p>ModifyProtectionModuleRuleRequest</p>
 */
public class ModifyProtectionModuleRuleRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DefenseType")
    @com.aliyun.core.annotation.Validation(required = true)
    private String defenseType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Domain")
    @com.aliyun.core.annotation.Validation(required = true)
    private String domain;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("LockVersion")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long lockVersion;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rule")
    @com.aliyun.core.annotation.Validation(required = true)
    private String rule;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RuleId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long ruleId;

    private ModifyProtectionModuleRuleRequest(Builder builder) {
        super(builder);
        this.defenseType = builder.defenseType;
        this.domain = builder.domain;
        this.instanceId = builder.instanceId;
        this.lockVersion = builder.lockVersion;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.rule = builder.rule;
        this.ruleId = builder.ruleId;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyProtectionModuleRuleRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return defenseType
     */
    public String getDefenseType() {
        return this.defenseType;
    }

    /**
     * @return domain
     */
    public String getDomain() {
        return this.domain;
    }

    /**
     * @return instanceId
     */
    public String getInstanceId() {
        return this.instanceId;
    }

    /**
     * @return lockVersion
     */
    public Long getLockVersion() {
        return this.lockVersion;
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
     * @return rule
     */
    public String getRule() {
        return this.rule;
    }

    /**
     * @return ruleId
     */
    public Long getRuleId() {
        return this.ruleId;
    }

    public static final class Builder extends Request.Builder<ModifyProtectionModuleRuleRequest, Builder> {
        private String defenseType; 
        private String domain; 
        private String instanceId; 
        private Long lockVersion; 
        private String regionId; 
        private String resourceGroupId; 
        private String rule; 
        private Long ruleId; 

        private Builder() {
            super();
        } 

        private Builder(ModifyProtectionModuleRuleRequest request) {
            super(request);
            this.defenseType = request.defenseType;
            this.domain = request.domain;
            this.instanceId = request.instanceId;
            this.lockVersion = request.lockVersion;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.rule = request.rule;
            this.ruleId = request.ruleId;
        } 

        /**
         * <p>The protection feature module to which the rule configuration belongs. Valid values:</p>
         * <ul>
         * <li><p><strong>tamperproof</strong>: web tamper-proofing rules.</p>
         * </li>
         * <li><p><strong>dlp</strong>: sensitive information leak prevention rules.</p>
         * </li>
         * <li><p><strong>ng_account</strong>: account security rules.</p>
         * </li>
         * <li><p><strong>bot_intelligence</strong>: crawler threat intelligence.</p>
         * </li>
         * <li><p><strong>antifraud</strong>: data risk control protection requests.</p>
         * </li>
         * <li><p><strong>antifraud_js</strong>: data risk control JS insertion pages.</p>
         * </li>
         * <li><p><strong>bot_algorithm</strong>: intelligent algorithm rules for bot management.</p>
         * </li>
         * <li><p><strong>bot_wxbb_pkg</strong>: version protection rules for app protection.</p>
         * </li>
         * <li><p><strong>bot_wxbb</strong>: path protection rules for app protection.</p>
         * </li>
         * <li><p><strong>ac_blacklist</strong>: IP blacklist rules.</p>
         * </li>
         * <li><p><strong>ac_highfreq</strong>: automatic blocking rules for high-frequency web attack IP addresses.</p>
         * </li>
         * <li><p><strong>ac_dirscan</strong>: folder scan protection rules.</p>
         * </li>
         * <li><p><strong>ac_custom</strong>: custom mitigation policy rules.</p>
         * </li>
         * <li><p><strong>whitelist</strong>: whitelist rules.</p>
         * </li>
         * </ul>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ac_custom</p>
         */
        public Builder defenseType(String defenseType) {
            this.putQueryParameter("DefenseType", defenseType);
            this.defenseType = defenseType;
            return this;
        }

        /**
         * <p>The domain name whose rule configurations you want to modify.</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> to query all domain names that are added to WAF for protection.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p><a href="http://www.example.com">www.example.com</a></p>
         */
        public Builder domain(String domain) {
            this.putQueryParameter("Domain", domain);
            this.domain = domain;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> to query instance ID of the current WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf-cn-0xldbqt****</p>
         */
        public Builder instanceId(String instanceId) {
            this.putQueryParameter("InstanceId", instanceId);
            this.instanceId = instanceId;
            return this;
        }

        /**
         * <p>The version number of the rule configuration to modify.</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/100398.html">DescribeProtectionModuleRules</a> to query the version number of a rule configuration.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2</p>
         */
        public Builder lockVersion(Long lockVersion) {
            this.putQueryParameter("LockVersion", lockVersion);
            this.lockVersion = lockVersion;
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
         * <p>The ID of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-aek2lav****s77i</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The rule configuration content, specified as a string converted from a JSON object constructed with a series of parameters.</p>
         * <blockquote>
         * <p>The specific parameters vary depending on the protection module configuration (<strong>DefenseType</strong>) you specify. For more information, see the detailed description of the Rule parameter.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;action&quot;:&quot;monitor&quot;,&quot;name&quot;:&quot;test&quot;,&quot;scene&quot;:&quot;custom_acl&quot;,&quot;conditions&quot;:[{&quot;opCode&quot;:1,&quot;key&quot;:&quot;URL&quot;,&quot;values&quot;:&quot;/example&quot;}]}</p>
         */
        public Builder rule(String rule) {
            this.putQueryParameter("Rule", rule);
            this.rule = rule;
            return this;
        }

        /**
         * <p>The ID of the rule configuration to modify.</p>
         * <blockquote>
         * <p>You can call <a href="https://help.aliyun.com/document_detail/100398.html">DescribeProtectionModuleRules</a> to query the IDs of all created rules.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>369998</p>
         */
        public Builder ruleId(Long ruleId) {
            this.putQueryParameter("RuleId", ruleId);
            this.ruleId = ruleId;
            return this;
        }

        @Override
        public ModifyProtectionModuleRuleRequest build() {
            return new ModifyProtectionModuleRuleRequest(this);
        } 

    } 

}
