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
 * {@link DescribeResourceGroupsRequest} extends {@link RequestModel}
 *
 * <p>DescribeResourceGroupsRequest</p>
 */
public class DescribeResourceGroupsRequest extends Request {
    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AgentType")
    private String agentType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("AliyunResourceGroupIds")
    private java.util.List<String> aliyunResourceGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BusinessChannel")
    private String businessChannel;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("NeedContainResourceGroupWithOfficeSite")
    private Long needContainResourceGroupWithOfficeSite;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageNumber")
    private Integer pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("PageSize")
    private Integer pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Platform")
    private String platform;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceClassification")
    private String resourceClassification;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupIds")
    private java.util.List<String> resourceGroupIds;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ResourceGroupName")
    private String resourceGroupName;

    private DescribeResourceGroupsRequest(Builder builder) {
        super(builder);
        this.agentType = builder.agentType;
        this.aliyunResourceGroupIds = builder.aliyunResourceGroupIds;
        this.businessChannel = builder.businessChannel;
        this.needContainResourceGroupWithOfficeSite = builder.needContainResourceGroupWithOfficeSite;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.platform = builder.platform;
        this.resourceClassification = builder.resourceClassification;
        this.resourceGroupIds = builder.resourceGroupIds;
        this.resourceGroupName = builder.resourceGroupName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeResourceGroupsRequest create() {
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
     * @return aliyunResourceGroupIds
     */
    public java.util.List<String> getAliyunResourceGroupIds() {
        return this.aliyunResourceGroupIds;
    }

    /**
     * @return businessChannel
     */
    public String getBusinessChannel() {
        return this.businessChannel;
    }

    /**
     * @return needContainResourceGroupWithOfficeSite
     */
    public Long getNeedContainResourceGroupWithOfficeSite() {
        return this.needContainResourceGroupWithOfficeSite;
    }

    /**
     * @return pageNumber
     */
    public Integer getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Integer getPageSize() {
        return this.pageSize;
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
     * @return resourceGroupIds
     */
    public java.util.List<String> getResourceGroupIds() {
        return this.resourceGroupIds;
    }

    /**
     * @return resourceGroupName
     */
    public String getResourceGroupName() {
        return this.resourceGroupName;
    }

    public static final class Builder extends Request.Builder<DescribeResourceGroupsRequest, Builder> {
        private String agentType; 
        private java.util.List<String> aliyunResourceGroupIds; 
        private String businessChannel; 
        private Long needContainResourceGroupWithOfficeSite; 
        private Integer pageNumber; 
        private Integer pageSize; 
        private String platform; 
        private String resourceClassification; 
        private java.util.List<String> resourceGroupIds; 
        private String resourceGroupName; 

        private Builder() {
            super();
        } 

        private Builder(DescribeResourceGroupsRequest request) {
            super(request);
            this.agentType = request.agentType;
            this.aliyunResourceGroupIds = request.aliyunResourceGroupIds;
            this.businessChannel = request.businessChannel;
            this.needContainResourceGroupWithOfficeSite = request.needContainResourceGroupWithOfficeSite;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.platform = request.platform;
            this.resourceClassification = request.resourceClassification;
            this.resourceGroupIds = request.resourceGroupIds;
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
         * <p>The cloud platform resource group IDs.</p>
         */
        public Builder aliyunResourceGroupIds(java.util.List<String> aliyunResourceGroupIds) {
            this.putQueryParameter("AliyunResourceGroupIds", aliyunResourceGroupIds);
            this.aliyunResourceGroupIds = aliyunResourceGroupIds;
            return this;
        }

        /**
         * <p>The channel tag.</p>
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
         * <blockquote>
         * <p>This parameter is not available for public use.</p>
         * </blockquote>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder needContainResourceGroupWithOfficeSite(Long needContainResourceGroupWithOfficeSite) {
            this.putQueryParameter("NeedContainResourceGroupWithOfficeSite", needContainResourceGroupWithOfficeSite);
            this.needContainResourceGroupWithOfficeSite = needContainResourceGroupWithOfficeSite;
            return this;
        }

        /**
         * <p>The page number.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Integer pageNumber) {
            this.putQueryParameter("PageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of entries per page.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder pageSize(Integer pageSize) {
            this.putQueryParameter("PageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <blockquote>
         * <p>Fixed value: AliyunConsole.</p>
         * <ul>
         * <li>For Wuying Workspace Enterprise Edition, always pass AliyunConsole. Other platforms are not currently available for public use.</li>
         * </ul>
         * </blockquote>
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
         * <p>The resource classification in the resource group.</p>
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
         * <p>The list of resource group IDs.</p>
         */
        public Builder resourceGroupIds(java.util.List<String> resourceGroupIds) {
            this.putQueryParameter("ResourceGroupIds", resourceGroupIds);
            this.resourceGroupIds = resourceGroupIds;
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
        public DescribeResourceGroupsRequest build() {
            return new DescribeResourceGroupsRequest(this);
        } 

    } 

}
