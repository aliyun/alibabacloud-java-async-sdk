// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.dlfnext20250310.models;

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
 * {@link LanceTableTask} extends {@link TeaModel}
 *
 * <p>LanceTableTask</p>
 */
public class LanceTableTask extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("branch")
    @com.aliyun.core.annotation.Validation(maxLength = 2048)
    private String branch;

    @com.aliyun.core.annotation.NameInMap("catalogId")
    private String catalogId;

    @com.aliyun.core.annotation.NameInMap("compactEnabled")
    private Boolean compactEnabled;

    @com.aliyun.core.annotation.NameInMap("config")
    private java.util.Map<String, String> config;

    @com.aliyun.core.annotation.NameInMap("configVersion")
    private Long configVersion;

    @com.aliyun.core.annotation.NameInMap("deploymentId")
    private String deploymentId;

    @com.aliyun.core.annotation.NameInMap("due")
    private Boolean due;

    @com.aliyun.core.annotation.NameInMap("indexEnabled")
    private Boolean indexEnabled;

    @com.aliyun.core.annotation.NameInMap("intervalSeconds")
    private Integer intervalSeconds;

    @com.aliyun.core.annotation.NameInMap("namespaceName")
    @com.aliyun.core.annotation.Validation(maxLength = 2048)
    private String namespaceName;

    @com.aliyun.core.annotation.NameInMap("nextRunAt")
    private Long nextRunAt;

    @com.aliyun.core.annotation.NameInMap("status")
    private String status;

    @com.aliyun.core.annotation.NameInMap("tableName")
    @com.aliyun.core.annotation.Validation(maxLength = 2048)
    private String tableName;

    @com.aliyun.core.annotation.NameInMap("tableUri")
    @com.aliyun.core.annotation.Validation(maxLength = 2048)
    private String tableUri;

    @com.aliyun.core.annotation.NameInMap("updatedAt")
    private Long updatedAt;

    private LanceTableTask(Builder builder) {
        this.branch = builder.branch;
        this.catalogId = builder.catalogId;
        this.compactEnabled = builder.compactEnabled;
        this.config = builder.config;
        this.configVersion = builder.configVersion;
        this.deploymentId = builder.deploymentId;
        this.due = builder.due;
        this.indexEnabled = builder.indexEnabled;
        this.intervalSeconds = builder.intervalSeconds;
        this.namespaceName = builder.namespaceName;
        this.nextRunAt = builder.nextRunAt;
        this.status = builder.status;
        this.tableName = builder.tableName;
        this.tableUri = builder.tableUri;
        this.updatedAt = builder.updatedAt;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static LanceTableTask create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return branch
     */
    public String getBranch() {
        return this.branch;
    }

    /**
     * @return catalogId
     */
    public String getCatalogId() {
        return this.catalogId;
    }

    /**
     * @return compactEnabled
     */
    public Boolean getCompactEnabled() {
        return this.compactEnabled;
    }

    /**
     * @return config
     */
    public java.util.Map<String, String> getConfig() {
        return this.config;
    }

    /**
     * @return configVersion
     */
    public Long getConfigVersion() {
        return this.configVersion;
    }

    /**
     * @return deploymentId
     */
    public String getDeploymentId() {
        return this.deploymentId;
    }

    /**
     * @return due
     */
    public Boolean getDue() {
        return this.due;
    }

    /**
     * @return indexEnabled
     */
    public Boolean getIndexEnabled() {
        return this.indexEnabled;
    }

    /**
     * @return intervalSeconds
     */
    public Integer getIntervalSeconds() {
        return this.intervalSeconds;
    }

    /**
     * @return namespaceName
     */
    public String getNamespaceName() {
        return this.namespaceName;
    }

    /**
     * @return nextRunAt
     */
    public Long getNextRunAt() {
        return this.nextRunAt;
    }

    /**
     * @return status
     */
    public String getStatus() {
        return this.status;
    }

    /**
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return tableUri
     */
    public String getTableUri() {
        return this.tableUri;
    }

    /**
     * @return updatedAt
     */
    public Long getUpdatedAt() {
        return this.updatedAt;
    }

    public static final class Builder {
        private String branch; 
        private String catalogId; 
        private Boolean compactEnabled; 
        private java.util.Map<String, String> config; 
        private Long configVersion; 
        private String deploymentId; 
        private Boolean due; 
        private Boolean indexEnabled; 
        private Integer intervalSeconds; 
        private String namespaceName; 
        private Long nextRunAt; 
        private String status; 
        private String tableName; 
        private String tableUri; 
        private Long updatedAt; 

        private Builder() {
        } 

        private Builder(LanceTableTask model) {
            this.branch = model.branch;
            this.catalogId = model.catalogId;
            this.compactEnabled = model.compactEnabled;
            this.config = model.config;
            this.configVersion = model.configVersion;
            this.deploymentId = model.deploymentId;
            this.due = model.due;
            this.indexEnabled = model.indexEnabled;
            this.intervalSeconds = model.intervalSeconds;
            this.namespaceName = model.namespaceName;
            this.nextRunAt = model.nextRunAt;
            this.status = model.status;
            this.tableName = model.tableName;
            this.tableUri = model.tableUri;
            this.updatedAt = model.updatedAt;
        } 

        /**
         * branch.
         */
        public Builder branch(String branch) {
            this.branch = branch;
            return this;
        }

        /**
         * catalogId.
         */
        public Builder catalogId(String catalogId) {
            this.catalogId = catalogId;
            return this;
        }

        /**
         * compactEnabled.
         */
        public Builder compactEnabled(Boolean compactEnabled) {
            this.compactEnabled = compactEnabled;
            return this;
        }

        /**
         * <p>JSON object，键和值均为字符串；未配置时返回空对象 {}。</p>
         */
        public Builder config(java.util.Map<String, String> config) {
            this.config = config;
            return this;
        }

        /**
         * configVersion.
         */
        public Builder configVersion(Long configVersion) {
            this.configVersion = configVersion;
            return this;
        }

        /**
         * deploymentId.
         */
        public Builder deploymentId(String deploymentId) {
            this.deploymentId = deploymentId;
            return this;
        }

        /**
         * due.
         */
        public Builder due(Boolean due) {
            this.due = due;
            return this;
        }

        /**
         * indexEnabled.
         */
        public Builder indexEnabled(Boolean indexEnabled) {
            this.indexEnabled = indexEnabled;
            return this;
        }

        /**
         * intervalSeconds.
         */
        public Builder intervalSeconds(Integer intervalSeconds) {
            this.intervalSeconds = intervalSeconds;
            return this;
        }

        /**
         * namespaceName.
         */
        public Builder namespaceName(String namespaceName) {
            this.namespaceName = namespaceName;
            return this;
        }

        /**
         * nextRunAt.
         */
        public Builder nextRunAt(Long nextRunAt) {
            this.nextRunAt = nextRunAt;
            return this;
        }

        /**
         * status.
         */
        public Builder status(String status) {
            this.status = status;
            return this;
        }

        /**
         * tableName.
         */
        public Builder tableName(String tableName) {
            this.tableName = tableName;
            return this;
        }

        /**
         * tableUri.
         */
        public Builder tableUri(String tableUri) {
            this.tableUri = tableUri;
            return this;
        }

        /**
         * updatedAt.
         */
        public Builder updatedAt(Long updatedAt) {
            this.updatedAt = updatedAt;
            return this;
        }

        public LanceTableTask build() {
            return new LanceTableTask(this);
        } 

    } 

}
