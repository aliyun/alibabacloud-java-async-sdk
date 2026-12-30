// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.waf_openapi20211001.models;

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
 * {@link ModifyTemplateResourcesRequest} extends {@link RequestModel}
 *
 * <p>ModifyTemplateResourcesRequest</p>
 */
public class ModifyTemplateResourcesRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindAssets")
    private java.util.List<String> bindAssets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindResourceGroups")
    private java.util.List<String> bindResourceGroups;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BindResources")
    private java.util.List<String> bindResources;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ClientToken")
    private String clientToken;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DryRun")
    private Boolean dryRun;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("InstanceId")
    @com.aliyun.core.annotation.Validation(required = true)
    private String instanceId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceManagerResourceGroupId")
    private String resourceManagerResourceGroupId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("TemplateId")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long templateId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnbindAssets")
    private java.util.List<String> unbindAssets;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnbindResourceGroups")
    private java.util.List<String> unbindResourceGroups;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("UnbindResources")
    private java.util.List<String> unbindResources;

    private ModifyTemplateResourcesRequest(Builder builder) {
        super(builder);
        this.bindAssets = builder.bindAssets;
        this.bindResourceGroups = builder.bindResourceGroups;
        this.bindResources = builder.bindResources;
        this.clientToken = builder.clientToken;
        this.dryRun = builder.dryRun;
        this.instanceId = builder.instanceId;
        this.regionId = builder.regionId;
        this.resourceManagerResourceGroupId = builder.resourceManagerResourceGroupId;
        this.templateId = builder.templateId;
        this.unbindAssets = builder.unbindAssets;
        this.unbindResourceGroups = builder.unbindResourceGroups;
        this.unbindResources = builder.unbindResources;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ModifyTemplateResourcesRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return bindAssets
     */
    public java.util.List<String> getBindAssets() {
        return this.bindAssets;
    }

    /**
     * @return bindResourceGroups
     */
    public java.util.List<String> getBindResourceGroups() {
        return this.bindResourceGroups;
    }

    /**
     * @return bindResources
     */
    public java.util.List<String> getBindResources() {
        return this.bindResources;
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
     * @return resourceManagerResourceGroupId
     */
    public String getResourceManagerResourceGroupId() {
        return this.resourceManagerResourceGroupId;
    }

    /**
     * @return templateId
     */
    public Long getTemplateId() {
        return this.templateId;
    }

    /**
     * @return unbindAssets
     */
    public java.util.List<String> getUnbindAssets() {
        return this.unbindAssets;
    }

    /**
     * @return unbindResourceGroups
     */
    public java.util.List<String> getUnbindResourceGroups() {
        return this.unbindResourceGroups;
    }

    /**
     * @return unbindResources
     */
    public java.util.List<String> getUnbindResources() {
        return this.unbindResources;
    }

    public static final class Builder extends Request.Builder<ModifyTemplateResourcesRequest, Builder> {
        private java.util.List<String> bindAssets; 
        private java.util.List<String> bindResourceGroups; 
        private java.util.List<String> bindResources; 
        private String clientToken; 
        private Boolean dryRun; 
        private String instanceId; 
        private String regionId; 
        private String resourceManagerResourceGroupId; 
        private Long templateId; 
        private java.util.List<String> unbindAssets; 
        private java.util.List<String> unbindResourceGroups; 
        private java.util.List<String> unbindResources; 

        private Builder() {
            super();
        } 

        private Builder(ModifyTemplateResourcesRequest request) {
            super(request);
            this.bindAssets = request.bindAssets;
            this.bindResourceGroups = request.bindResourceGroups;
            this.bindResources = request.bindResources;
            this.clientToken = request.clientToken;
            this.dryRun = request.dryRun;
            this.instanceId = request.instanceId;
            this.regionId = request.regionId;
            this.resourceManagerResourceGroupId = request.resourceManagerResourceGroupId;
            this.templateId = request.templateId;
            this.unbindAssets = request.unbindAssets;
            this.unbindResourceGroups = request.unbindResourceGroups;
            this.unbindResources = request.unbindResources;
        } 

        /**
         * <p>The IDs of the protection assets to bind. Specify the value in the [&quot;XX1&quot;,&quot;XX2&quot;,...] format.</p>
         */
        public Builder bindAssets(java.util.List<String> bindAssets) {
            this.putQueryParameter("BindAssets", bindAssets);
            this.bindAssets = bindAssets;
            return this;
        }

        /**
         * <p>The protection object groups to bind. Specify the value in the [<strong>&quot;group1&quot;,&quot;group2&quot;,...</strong>] format.</p>
         */
        public Builder bindResourceGroups(java.util.List<String> bindResourceGroups) {
            this.putQueryParameter("BindResourceGroups", bindResourceGroups);
            this.bindResourceGroups = bindResourceGroups;
            return this;
        }

        /**
         * <p>The protection objects to bind. Specify the value in the [<strong>&quot;XX1&quot;,&quot;XX2&quot;,...</strong>] format.</p>
         */
        public Builder bindResources(java.util.List<String> bindResources) {
            this.putQueryParameter("BindResources", bindResources);
            this.bindResources = bindResources;
            return this;
        }

        /**
         * <p>The client token that is used to ensure the idempotence of the request. If you do not specify this parameter, idempotence is not verified. The client generates the token value and ensures that it is unique across different requests. Use a UUID. The token must be 1 to 64 characters in length and can contain only letters, digits, and hyphens (-). It is case-sensitive.</p>
         * <ul>
         * <li><p>When you retry a request, use the same <strong>ClientToken</strong> and keep other business request parameters unchanged.</p>
         * </li>
         * <li><p>Within the idempotence validity period, if the original request is successfully executed, a repeated request returns the business result of the original request.</p>
         * </li>
         * <li><p>If the original request is being processed, the <strong>IdempotentRequestInProgress</strong> error is returned. Try again later.</p>
         * </li>
         * <li><p>If you use the same <strong>ClientToken</strong> but specify different business request parameters, the <strong>IdempotentParameterMismatch</strong> error is returned.</p>
         * </li>
         * <li><p>The idempotence record of a successful request is valid for <strong>10</strong> minutes. After the validity period expires, a repeated request may be executed again.</p>
         * </li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>123e4567-e89b-12d3-a456-426614174000</p>
         */
        public Builder clientToken(String clientToken) {
            this.putQueryParameter("ClientToken", clientToken);
            this.clientToken = clientToken;
            return this;
        }

        /**
         * <p>Specifies whether to enable the dry-run mode. If you do not specify this parameter, a normal request is initiated. Valid values:</p>
         * <ul>
         * <li><strong>true</strong>: initiates a dry-run request. The system only checks whether the request meets the execution conditions and does not perform the operations specified in the request. If the dry run fails, the system returns the corresponding error code. If the dry run succeeds, the system returns the Defense.Control.DryRunOperation error code.</li>
         * <li><strong>false</strong>: initiates a normal request. If the check succeeds, the system performs the operations specified in the request.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder dryRun(Boolean dryRun) {
            this.putQueryParameter("DryRun", dryRun);
            this.dryRun = dryRun;
            return this;
        }

        /**
         * <p>Instance ID of the WAF instance.</p>
         * <blockquote>
         * <p>You can call the <a href="https://help.aliyun.com/document_detail/433756.html">DescribeInstance</a> operation to query instance ID of the WAF instance.</p>
         * </blockquote>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>waf_cdnsdf3****</p>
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
         * <p>The ID of the Alibaba Cloud resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acfm***q</p>
         */
        public Builder resourceManagerResourceGroupId(String resourceManagerResourceGroupId) {
            this.putQueryParameter("ResourceManagerResourceGroupId", resourceManagerResourceGroupId);
            this.resourceManagerResourceGroupId = resourceManagerResourceGroupId;
            return this;
        }

        /**
         * <p>The ID of the protection template.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>2291</p>
         */
        public Builder templateId(Long templateId) {
            this.putQueryParameter("TemplateId", templateId);
            this.templateId = templateId;
            return this;
        }

        /**
         * <p>The IDs of the protection assets to unbind. Specify the value in the [&quot;XX1&quot;,&quot;XX2&quot;,...] format.</p>
         */
        public Builder unbindAssets(java.util.List<String> unbindAssets) {
            this.putQueryParameter("UnbindAssets", unbindAssets);
            this.unbindAssets = unbindAssets;
            return this;
        }

        /**
         * <p>The protection object groups to unbind. Specify the value in the [<strong>&quot;group1&quot;,&quot;group2&quot;,...</strong>] format.</p>
         */
        public Builder unbindResourceGroups(java.util.List<String> unbindResourceGroups) {
            this.putQueryParameter("UnbindResourceGroups", unbindResourceGroups);
            this.unbindResourceGroups = unbindResourceGroups;
            return this;
        }

        /**
         * <p>The protection objects to unbind. Specify the value in the [<strong>&quot;XX1&quot;,&quot;XX2&quot;,...</strong>] format.</p>
         */
        public Builder unbindResources(java.util.List<String> unbindResources) {
            this.putQueryParameter("UnbindResources", unbindResources);
            this.unbindResources = unbindResources;
            return this;
        }

        @Override
        public ModifyTemplateResourcesRequest build() {
            return new ModifyTemplateResourcesRequest(this);
        } 

    } 

}
