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
 * {@link OptimizationProject} extends {@link TeaModel}
 *
 * <p>OptimizationProject</p>
 */
public class OptimizationProject extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("agentSpaceName")
    private String agentSpaceName;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, ?> config;

    @com.aliyun.core.annotation.NameInMap("createTime")
    private String createTime;

    @com.aliyun.core.annotation.NameInMap("description")
    private String description;

    @com.aliyun.core.annotation.NameInMap("displayName")
    private String displayName;

    @com.aliyun.core.annotation.NameInMap("projectId")
    private String projectId;

    @com.aliyun.core.annotation.NameInMap("projectName")
    private String projectName;

    @com.aliyun.core.annotation.NameInMap("regionId")
    private String regionId;

    @com.aliyun.core.annotation.NameInMap("resources")
    private java.util.List<OptimizationProjectResource> resources;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("summary")
    private java.util.Map<String, ?> summary;

    @com.aliyun.core.annotation.NameInMap("updateTime")
    private String updateTime;

    private OptimizationProject(Builder builder) {
        this.agentSpaceName = builder.agentSpaceName;
        this.config = builder.config;
        this.createTime = builder.createTime;
        this.description = builder.description;
        this.displayName = builder.displayName;
        this.projectId = builder.projectId;
        this.projectName = builder.projectName;
        this.regionId = builder.regionId;
        this.resources = builder.resources;
        this.status = builder.status;
        this.summary = builder.summary;
        this.updateTime = builder.updateTime;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static OptimizationProject create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return agentSpaceName
     */
    public String getAgentSpaceName() {
        return this.agentSpaceName;
    }

    /**
     * @return config
     */
    public java.util.Map<String, ?> getConfig() {
        return this.config;
    }

    /**
     * @return createTime
     */
    public String getCreateTime() {
        return this.createTime;
    }

    /**
     * @return description
     */
    public String getDescription() {
        return this.description;
    }

    /**
     * @return displayName
     */
    public String getDisplayName() {
        return this.displayName;
    }

    /**
     * @return projectId
     */
    public String getProjectId() {
        return this.projectId;
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return resources
     */
    public java.util.List<OptimizationProjectResource> getResources() {
        return this.resources;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return summary
     */
    public java.util.Map<String, ?> getSummary() {
        return this.summary;
    }

    /**
     * @return updateTime
     */
    public String getUpdateTime() {
        return this.updateTime;
    }

    public static final class Builder {
        private String agentSpaceName; 
        private java.util.Map<String, ?> config; 
        private String createTime; 
        private String description; 
        private String displayName; 
        private String projectId; 
        private String projectName; 
        private String regionId; 
        private java.util.List<OptimizationProjectResource> resources; 
        private String status; 
        private java.util.Map<String, ?> summary; 
        private String updateTime; 

        private Builder() {
        } 

        private Builder(OptimizationProject model) {
            this.agentSpaceName = model.agentSpaceName;
            this.config = model.config;
            this.createTime = model.createTime;
            this.description = model.description;
            this.displayName = model.displayName;
            this.projectId = model.projectId;
            this.projectName = model.projectName;
            this.regionId = model.regionId;
            this.resources = model.resources;
            this.status = model.status;
            this.summary = model.summary;
            this.updateTime = model.updateTime;
        } 

        /**
         * <p>The name of the associated AgentSpace.</p>
         * 
         * <strong>example:</strong>
         * <p>wx-coding</p>
         */
        public Builder agentSpaceName(String agentSpaceName) {
            this.agentSpaceName = agentSpaceName;
            return this;
        }

        /**
         * <p>The project configuration, including the trajectoryFilter object.</p>
         */
        public Builder config(java.util.Map<String, ?> config) {
            this.config = config;
            return this;
        }

        /**
         * <p>The creation time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T07:00:00Z</p>
         */
        public Builder createTime(String createTime) {
            this.createTime = createTime;
            return this;
        }

        /**
         * <p>The optimization project description.</p>
         * 
         * <strong>example:</strong>
         * <p>Improve issue identification and answer accuracy</p>
         */
        public Builder description(String description) {
            this.description = description;
            return this;
        }

        /**
         * <p>The optimization project display name.</p>
         * 
         * <strong>example:</strong>
         * <p>DingTalk Q&amp;A optimization</p>
         */
        public Builder displayName(String displayName) {
            this.displayName = displayName;
            return this;
        }

        /**
         * <p>The optimization project ID.</p>
         * 
         * <strong>example:</strong>
         * <p>optproj_8829da60c21d48189a2c058fd61d83db</p>
         */
        public Builder projectId(String projectId) {
            this.projectId = projectId;
            return this;
        }

        /**
         * <p>The optimization project name.</p>
         * 
         * <strong>example:</strong>
         * <p>dingtalk-qa</p>
         */
        public Builder projectName(String projectName) {
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The region where the project is located.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder regionId(String regionId) {
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The directly associated resources.</p>
         */
        public Builder resources(java.util.List<OptimizationProjectResource> resources) {
            this.resources = resources;
            return this;
        }

        /**
         * <p>Projects that can be queried are in the Active state.</p>
         * 
         * <strong>example:</strong>
         * <p>Active</p>
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * <p>The execution mode, filter scope, and automated summary.</p>
         */
        public Builder summary(java.util.Map<String, ?> summary) {
            this.summary = summary;
            return this;
        }

        /**
         * <p>The update time.</p>
         * 
         * <strong>example:</strong>
         * <p>2026-11-30T08:00:00Z</p>
         */
        public Builder updateTime(String updateTime) {
            this.updateTime = updateTime;
            return this;
        }

        public OptimizationProject build() {
            return new OptimizationProject(this);
        } 

    } 

}
