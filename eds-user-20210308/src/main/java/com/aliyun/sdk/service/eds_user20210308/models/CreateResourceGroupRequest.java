// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.eds_user20210308.models;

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
 * {@link CreateResourceGroupRequest} extends {@link RequestModel}
 *
 * <p>CreateResourceGroupRequest</p>
 */
public class CreateResourceGroupRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentType")
    private String agentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("EnableAliyunResourceGroup")
    private Boolean enableAliyunResourceGroup;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IsResourceGroupWithOfficeSite")
    private Long isResourceGroupWithOfficeSite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Platform")
    private String platform;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceClassification")
    private String resourceClassification;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupDescription")
    private String resourceGroupDescription;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupName")
    private String resourceGroupName;

    private CreateResourceGroupRequest(Builder builder) {
        super(builder);
        this.agentType = builder.agentType;
        this.businessChannel = builder.businessChannel;
        this.enableAliyunResourceGroup = builder.enableAliyunResourceGroup;
        this.isResourceGroupWithOfficeSite = builder.isResourceGroupWithOfficeSite;
        this.platform = builder.platform;
        this.resourceClassification = builder.resourceClassification;
        this.resourceGroupDescription = builder.resourceGroupDescription;
        this.resourceGroupName = builder.resourceGroupName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static CreateResourceGroupRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentType
     */
    public String getAgentType() {
        return this.agentType;
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return enableAliyunResourceGroup
     */
    public Boolean getEnableAliyunResourceGroup() {
        return this.enableAliyunResourceGroup;
    }

    /**
     * @return isResourceGroupWithOfficeSite
     */
    public Long getIsResourceGroupWithOfficeSite() {
        return this.isResourceGroupWithOfficeSite;
    }

    /**
     * @return platform
     */
    public String getPlatform() {
        return this.platform;
    }

    /**
     * @return resourceClassification
     */
    public String getResourceClassification() {
        return this.resourceClassification;
    }

    /**
     * @return resourceGroupDescription
     */
    public String getResourceGroupDescription() {
        return this.resourceGroupDescription;
    }

    /**
     * @return resourceGroupName
     */
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public static final class Builder extends Request.Builder<CreateResourceGroupRequest, Builder> {
        private String agentType; 
        private String businessChannel; 
        private Boolean enableAliyunResourceGroup; 
        private Long isResourceGroupWithOfficeSite; 
        private String platform; 
        private String resourceClassification; 
        private String resourceGroupDescription; 
        private String resourceGroupName; 

        private Builder() {
            super();
        } 

        private Builder(CreateResourceGroupRequest request) {
            super(request);
            this.agentType = request.agentType;
            this.businessChannel = request.businessChannel;
            this.enableAliyunResourceGroup = request.enableAliyunResourceGroup;
            this.isResourceGroupWithOfficeSite = request.isResourceGroupWithOfficeSite;
            this.platform = request.platform;
            this.resourceClassification = request.resourceClassification;
            this.resourceGroupDescription = request.resourceGroupDescription;
            this.resourceGroupName = request.resourceGroupName;
        } 

        /**
         * <p>The agent subtype of the DesktopAgent resource group. Valid values: JVSClaw and HermesAgent.</p>
         * 
         * <strong>example:</strong>
         * <p>JVSClaw</p>
         */
        public Builder agentType(String agentType) {
            this.putQueryParameter("AgentType", agentType);
            this.agentType = agentType;
            return this;
        }

        /**
         * <p>The channel.</p>
         * 
         * <strong>example:</strong>
         * <p>ENTERPRISE</p>
         */
        public Builder businessChannel(String businessChannel) {
            this.putQueryParameter("BusinessChannel", businessChannel);
            this.businessChannel = businessChannel;
            return this;
        }

        /**
         * <p>Specifies whether to create an Alibaba Cloud resource group at the same time. This is supported only for resource groups in the Default category.</p>
         */
        public Builder enableAliyunResourceGroup(Boolean enableAliyunResourceGroup) {
            this.putQueryParameter("EnableAliyunResourceGroup", enableAliyunResourceGroup);
            this.enableAliyunResourceGroup = enableAliyunResourceGroup;
            return this;
        }

        /**
         * <blockquote>
         * <p>This parameter is not publicly available.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder isResourceGroupWithOfficeSite(Long isResourceGroupWithOfficeSite) {
            this.putQueryParameter("IsResourceGroupWithOfficeSite", isResourceGroupWithOfficeSite);
            this.isResourceGroupWithOfficeSite = isResourceGroupWithOfficeSite;
            return this;
        }

        /**
         * <p>For Elastic Desktop Service Enterprise Edition, set the value to <code>AliyunConsole</code>. Other platforms are not supported.</p>
         * 
         * <strong>example:</strong>
         * <p>AliyunConsole</p>
         */
        public Builder platform(String platform) {
            this.putQueryParameter("Platform", platform);
            this.platform = platform;
            return this;
        }

        /**
         * <p>The category of the resource.</p>
         * 
         * <strong>example:</strong>
         * <p>Default</p>
         */
        public Builder resourceClassification(String resourceClassification) {
            this.putQueryParameter("ResourceClassification", resourceClassification);
            this.resourceClassification = resourceClassification;
            return this;
        }

        /**
         * <p>The description of the resource group. This parameter is optional. The description can be up to 500 characters in length and is saved as the original value.</p>
         * 
         * <strong>example:</strong>
         * <p>Department A resource group</p>
         */
        public Builder resourceGroupDescription(String resourceGroupDescription) {
            this.putQueryParameter("ResourceGroupDescription", resourceGroupDescription);
            this.resourceGroupDescription = resourceGroupDescription;
            return this;
        }

        /**
         * <p>The name of the resource group.</p>
         * 
         * <strong>example:</strong>
         * <p>Department A resource group</p>
         */
        public Builder resourceGroupName(String resourceGroupName) {
            this.putQueryParameter("ResourceGroupName", resourceGroupName);
            this.resourceGroupName = resourceGroupName;
            return this;
        }

        @Override
        public CreateResourceGroupRequest build() {
            return new CreateResourceGroupRequest(this);
        } 

    } 

}
