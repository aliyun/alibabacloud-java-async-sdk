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

    @com.aliyun.core.annotation.NameInMap("RoleArn")
    private String roleArn;

    @com.aliyun.core.annotation.NameInMap("SourceSubPath")
    private String sourceSubPath;

    @com.aliyun.core.annotation.NameInMap("Uri")
    private String uri;

    private PaiDashboardImportMount(Builder builder) {
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceType = builder.dataSourceType;
        this.dataSourceVersion = builder.dataSourceVersion;
        this.id = builder.id;
        this.mountPath = builder.mountPath;
        this.roleArn = builder.roleArn;
        this.sourceSubPath = builder.sourceSubPath;
        this.uri = builder.uri;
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
     * @return roleArn
     */
    public String getRoleArn() {
        return this.roleArn;
    }

    /**
     * @return sourceSubPath
     */
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

    /**
     * @return uri
     */
    public String getUri() {
        return this.uri;
    }

    public static final class Builder {
        private String dataSourceId; 
        private String dataSourceType; 
        private String dataSourceVersion; 
        private String id; 
        private String mountPath; 
        private String roleArn; 
        private String sourceSubPath; 
        private String uri; 

        private Builder() {
        } 

        private Builder(PaiDashboardImportMount model) {
            this.dataSourceId = model.dataSourceId;
            this.dataSourceType = model.dataSourceType;
            this.dataSourceVersion = model.dataSourceVersion;
            this.id = model.id;
            this.mountPath = model.mountPath;
            this.roleArn = model.roleArn;
            this.sourceSubPath = model.sourceSubPath;
            this.uri = model.uri;
        } 

        /**
         * DataSourceId.
         */
        public Builder dataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * DataSourceType.
         */
        public Builder dataSourceType(String dataSourceType) {
            this.dataSourceType = dataSourceType;
            return this;
        }

        /**
         * DataSourceVersion.
         */
        public Builder dataSourceVersion(String dataSourceVersion) {
            this.dataSourceVersion = dataSourceVersion;
            return this;
        }

        /**
         * Id.
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * MountPath.
         */
        public Builder mountPath(String mountPath) {
            this.mountPath = mountPath;
            return this;
        }

        /**
         * RoleArn.
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * SourceSubPath.
         */
        public Builder sourceSubPath(String sourceSubPath) {
            this.sourceSubPath = sourceSubPath;
            return this;
        }

        /**
         * Uri.
         */
        public Builder uri(String uri) {
            this.uri = uri;
            return this;
        }

        public PaiDashboardImportMount build() {
            return new PaiDashboardImportMount(this);
        } 

    } 

}
