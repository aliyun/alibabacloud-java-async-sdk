// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.sls20201230.models;

import com.aliyun.sdk.gateway.sls.*;
import darabonba.core.*;
import darabonba.core.async.*;
import darabonba.core.sync.*;
import darabonba.core.client.*;
import darabonba.core.RequestModel;
import darabonba.core.TeaModel;
import com.aliyun.sdk.gateway.sls.models.*;

/**
 * 
 * {@link Project} extends {@link TeaModel}
 *
 * <p>Project</p>
 */
public class Project extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("dataRedundancyType")
    private String dataRedundancyType;

    @com.aliyun.core.annotation.NameInMap("description")
    @com.aliyun.core.annotation.Validation(required = true)
    private String description;

    @com.aliyun.core.annotation.NameInMap("internalEndpoint")
    private String internalEndpoint;

    @com.aliyun.core.annotation.NameInMap("internetEndpoint")
    private String internetEndpoint;

    @com.aliyun.core.annotation.NameInMap("lastModifyTime")
    private String lastModifyTime;

    @com.aliyun.core.annotation.NameInMap("owner")
    private String owner;

    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.NameInMap("quota")
    private java.util.Map<String, ?> quota;

    @com.aliyun.core.annotation.NameInMap("recycleBinEnabled")
    private Boolean recycleBinEnabled;

    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.NameInMap("resourceGroupId")
    private String resourceGroupId;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    private Project(Builder builder) {
        this.createTime = builder.createTime;
        this.dataRedundancyType = builder.dataRedundancyType;
        this.description = builder.description;
        this.internalEndpoint = builder.internalEndpoint;
        this.internetEndpoint = builder.internetEndpoint;
        this.lastModifyTime = builder.lastModifyTime;
        this.owner = builder.owner;
        this.projectName = builder.projectName;
        this.quota = builder.quota;
        this.recycleBinEnabled = builder.recycleBinEnabled;
        this.region = builder.region;
        this.resourceGroupId = builder.resourceGroupId;
        this.status = builder.status;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static Project create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return dataRedundancyType
     */
    public String getDataRedundancyType() {
        return this.dataRedundancyType;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return internalEndpoint
     */
    public String getInternalEndpoint() {
        return this.internalEndpoint;
    }

    /**
     * @return internetEndpoint
     */
    public String getInternetEndpoint() {
        return this.internetEndpoint;
    }

    /**
     * @return lastModifyTime
     */
    public String getLastModifyTime() {
        return this.lastModifyTime;
    }

    /**
     * @return owner
     */
    public String getOwner() {
        return this.owner;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return quota
     */
    public java.util.Map<String, ?> getQuota() {
        return this.quota;
    }

    /**
     * @return recycleBinEnabled
     */
    public Boolean getRecycleBinEnabled() {
        return this.recycleBinEnabled;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
    }

    /**
     * @return resourceGroupId
     */
    public String getResourceGroupId() {
        return this.resourceGroupId;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    public static final class Builder {
        private String createTime; 
        private String dataRedundancyType; 
        private String description; 
        private String internalEndpoint; 
        private String internetEndpoint; 
        private String lastModifyTime; 
        private String owner; 
        private String projectName; 
        private java.util.Map<String, ?> quota; 
        private Boolean recycleBinEnabled; 
        private String region; 
        private String resourceGroupId; 
        private String status; 

        private Builder() {
        } 

        private Builder(Project model) {
            this.createTime = model.createTime;
            this.dataRedundancyType = model.dataRedundancyType;
            this.description = model.description;
            this.internalEndpoint = model.internalEndpoint;
            this.internetEndpoint = model.internetEndpoint;
            this.lastModifyTime = model.lastModifyTime;
            this.owner = model.owner;
            this.projectName = model.projectName;
            this.quota = model.quota;
            this.recycleBinEnabled = model.recycleBinEnabled;
            this.region = model.region;
            this.resourceGroupId = model.resourceGroupId;
            this.status = model.status;
        } 

        /**
         * <p>The time when the project was created.</p>
         * 
         * <strong>example:</strong>
         * <p>2021-07-07 14:08:09</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The data redundancy type.</p>
         * 
         * <strong>example:</strong>
         * <p>LRS</p>
         */
        public Builder dataRedundancyType(String dataRedundancyType) {
            this.dataRedundancyType = dataRedundancyType;
            return this;
        }

        /**
         * <p>The description of the project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>Description of my-project</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The internal endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou-intranet.log.aliyuncs.com</p>
         */
        public Builder internalEndpoint(String internalEndpoint) {
            this.internalEndpoint = internalEndpoint;
            return this;
        }

        /**
         * <p>The public network access endpoint.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou.log.aliyuncs.com</p>
         */
        public Builder internetEndpoint(String internetEndpoint) {
            this.internetEndpoint = internetEndpoint;
            return this;
        }

        /**
         * <p>The time when the project was last updated.</p>
         * 
         * <strong>example:</strong>
         * <p>2022-04-18 13:30:19</p>
         */
        public Builder lastModifyTime(String lastModifyTime) {
            this.lastModifyTime = lastModifyTime;
            return this;
        }

        /**
         * <p>The Alibaba Cloud account to which the project belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>&quot;&quot;</p>
         */
        public Builder owner(String owner) {
            this.owner = owner;
            return this;
        }

        /**
         * <p>The name of the project, which is used as part of the host. The project name is globally unique within an Alibaba Cloud region and cannot be modified after creation.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>ali-test-project</p>
         */
        public Builder projectName(String projectName) {
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>project quota</p>
         * 
         * <strong>example:</strong>
         * <p>{
         *     &quot;key&quot;: &quot;project quota&quot;
         *   }</p>
         */
        public Builder quota(java.util.Map<String, ?> quota) {
            this.quota = quota;
            return this;
        }

        /**
         * <p>Specifies whether the recycle bin is enabled.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder recycleBinEnabled(Boolean recycleBinEnabled) {
            this.recycleBinEnabled = recycleBinEnabled;
            return this;
        }

        /**
         * <p>The region to which the project belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.region = region;
            return this;
        }

        /**
         * <p>The ID of the resource group to which the project belongs.</p>
         * 
         * <strong>example:</strong>
         * <p>rg-acf******sq</p>
         */
        public Builder resourceGroupId(String resourceGroupId) {
            this.resourceGroupId = resourceGroupId;
            return this;
        }

        /**
         * <p>The status of the project.</p>
         * <ul>
         * <li>Normal: normal</li>
         * <li>Disable: disabled</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>Normal</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        public Project build() {
            return new Project(this);
        } 

    } 

}
