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
 * {@link CreateProtectionModuleRuleRequest} extends {@link RequestModel}
 *
 * <p>CreateProtectionModuleRuleRequest</p>
 */
public class CreateProtectionModuleRuleRequest extends Request {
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
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Rule")
    @com.aliyun.core.annotation.Validation(required = true)
    private String rule;

    private CreateProtectionModuleRuleRequest(Builder builder) {
        super(builder);
        this.defenseType = builder.defenseType;
        this.domain = builder.domain;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resourceGroupId = builder.resourceGroupId;
        this.rule = builder.rule;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateProtectionModuleRuleRequest create() {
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

    public static final class Builder extends Request.Builder<CreateProtectionModuleRuleRequest, Builder> {
        private String defenseType; 
        private String domain; 
        private String instanceId; 
        private String regionId; 
        private String resourceGroupId; 
        private String rule; 

        private Builder() {
            super();
        } 

        private Builder(CreateProtectionModuleRuleRequest request) {
            super(request);
            this.defenseType = request.defenseType;
            this.domain = request.domain;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resourceGroupId = request.resourceGroupId;
            this.rule = request.rule;
        } 

        /**
         * <p>The protection feature to configure. Valid values:</p>
         * <ul>
         * <li><p><strong>waf-codec</strong>: decoding settings of the rule protection DPI engine.</p>
         * </li>
         * <li><p><strong>tamperproof</strong>: website tamper-proofing rule configuration.</p>
         * </li>
         * <li><p><strong>dlp</strong>: sensitive information leakage prevention rule configuration.</p>
         * </li>
         * <li><p><strong>ng_account</strong>: account security rule configuration.</p>
         * </li>
         * <li><p><strong>antifraud</strong>: data risk control request configuration.</p>
         * </li>
         * <li><p><strong>antifraud_js</strong>: data risk control JavaScript insertion page configuration.</p>
         * </li>
         * <li><p><strong>bot_algorithm</strong>: intelligent algorithm rules for bot management.</p>
         * </li>
         * <li><p><strong>bot_wxbb_pkg</strong>: version protection rules for app protection.</p>
         * </li>
         * <li><p><strong>bot_wxbb</strong>: path protection rules for app protection.</p>
         * </li>
         * <li><p><strong>ac_custom</strong>: custom protection policy rule configuration.</p>
         * </li>
         * <li><p><strong>whitelist</strong>: whitelist rule configuration.</p>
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
         * <p>The domain name for which you want to add a protection rule configuration.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/86373.html">DescribeDomainNames</a> operation to query all domain names that are added to WAF for protection.</p>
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
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/140857.html">DescribeInstanceInfo</a> operation to query instance ID of the current WAF instance.</p>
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
         * <p>The ID of the resource group to which the WAF instance belongs in Resource Management. Default value: empty, which indicates the default resource group.</p>
         * <p>For more information about resource groups, see <a href="https://help.aliyun.com/document_detail/94485.html">Create a resource group</a>.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-atstuj3rtop****</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.putQueryParameter("ResourceGroupId", resourceGroupId);
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The rule configuration content, which is a JSON string constructed from a series of parameters.</p>
         * <blockquote>
         * <p>The specific parameters vary based on the specified protection module (<strong>DefenseType</strong>). For more information, see the detailed description of the Rule parameter.</p>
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

        @Override
        public CreateProtectionModuleRuleRequest build() {
            return new CreateProtectionModuleRuleRequest(this);
        } 

    } 

}
