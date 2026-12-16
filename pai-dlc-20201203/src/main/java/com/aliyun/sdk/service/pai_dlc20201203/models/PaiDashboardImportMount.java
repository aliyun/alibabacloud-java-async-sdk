// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.pai_dlc20201203.models;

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
 * {@link PaiDashboardImportMount} extends {@link TeaModel}
 *
 * <p>PaiDashboardImportMount</p>
 */
public class PaiDashboardImportMount extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataSourceId")
    private String dataSourceId;

    @com.aliyun.core.annotation.NameInMap("DataSourceType")
    private String dataSourceType;

    @com.aliyun.core.annotation.NameInMap("DataSourceVersion")
    private String dataSourceVersion;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("MountPath")
    private String mountPath;

    @com.aliyun.core.annotation.NameInMap("SourceSubPath")
    private String sourceSubPath;

    private PaiDashboardImportMount(Builder builder) {
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceType = builder.dataSourceType;
        this.dataSourceVersion = builder.dataSourceVersion;
        this.id = builder.id;
        this.mountPath = builder.mountPath;
        this.sourceSubPath = builder.sourceSubPath;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PaiDashboardImportMount create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return dataSourceId
     */
    public String getDataSourceId() {
        return this.dataSourceId;
    }

    /**
     * @return dataSourceType
     */
    public String getDataSourceType() {
        return this.dataSourceType;
    }

    /**
     * @return dataSourceVersion
     */
    public String getDataSourceVersion() {
        return this.dataSourceVersion;
    }

    /**
     * @return id
     */
    public String getId() {
        return this.id;
    }

    /**
     * @return mountPath
     */
    public String getMountPath() {
        return this.mountPath;
    }

    /**
     * @return sourceSubPath
     */
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

    public static final class Builder {
        private String dataSourceId; 
        private String dataSourceType; 
        private String dataSourceVersion; 
        private String id; 
        private String mountPath; 
        private String sourceSubPath; 

        private Builder() {
        } 

        private Builder(PaiDashboardImportMount model) {
            this.dataSourceId = model.dataSourceId;
            this.dataSourceType = model.dataSourceType;
            this.dataSourceVersion = model.dataSourceVersion;
            this.id = model.id;
            this.mountPath = model.mountPath;
            this.sourceSubPath = model.sourceSubPath;
        } 

        /**
         * <p>The dataset ID of the current workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>d-example</p>
         */
        public Builder dataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * <p>The dataset type.</p>
         * 
         * <strong>example:</strong>
         * <p>nas</p>
         */
        public Builder dataSourceType(String dataSourceType) {
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * <p>The dataset version.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        public Builder dataSourceVersion(String dataSourceVersion) {
            this.dataSourceVersion = dataSourceVersion;
            return this;
        }

        /**
         * <p>The container mount ID.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>The platform-assigned read-only container path.</p>
         * 
         * <strong>example:</strong>
         * <p>/mnt/imports/a1b2c3d4e5f6</p>
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }

        /**
         * <p>The subdirectory relative to the dataset root directory.</p>
         * 
         * <strong>example:</strong>
         * <p>experiments/2026</p>
         */
        public Builder sourceSubPath(String sourceSubPath) {
            this.sourceSubPath = sourceSubPath;
            return this;
        }

        public PaiDashboardImportMount build() {
            return new PaiDashboardImportMount(this);
        } 

    } 

}
