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
 * {@link PaiDashboardImportMountInput} extends {@link TeaModel}
 *
 * <p>PaiDashboardImportMountInput</p>
 */
public class PaiDashboardImportMountInput extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("DataSourceId")
    private String dataSourceId;

    @com.aliyun.core.annotation.NameInMap("DataSourceVersion")
    private String dataSourceVersion;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("RoleArn")
    private String roleArn;

    @com.aliyun.core.annotation.NameInMap("SourceSubPath")
    private String sourceSubPath;

    @com.aliyun.core.annotation.NameInMap("Uri")
    private String uri;

    private PaiDashboardImportMountInput(Builder builder) {
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceVersion = builder.dataSourceVersion;
        this.id = builder.id;
        this.roleArn = builder.roleArn;
        this.sourceSubPath = builder.sourceSubPath;
        this.uri = builder.uri;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static PaiDashboardImportMountInput create() {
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
        private String dataSourceVersion; 
        private String id; 
        private String roleArn; 
        private String sourceSubPath; 
        private String uri; 

        private Builder() {
        } 

        private Builder(PaiDashboardImportMountInput model) {
            this.dataSourceId = model.dataSourceId;
            this.dataSourceVersion = model.dataSourceVersion;
            this.id = model.id;
            this.roleArn = model.roleArn;
            this.sourceSubPath = model.sourceSubPath;
            this.uri = model.uri;
        } 

        /**
         * <p>This parameter is mutually exclusive with Uri.</p>
         * 
         * <strong>example:</strong>
         * <p>d-example</p>
         */
        public Builder dataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
            return this;
        }

        /**
         * <p>This parameter applies only to DataSourceId.</p>
         * 
         * <strong>example:</strong>
         * <p>v2</p>
         */
        public Builder dataSourceVersion(String dataSourceVersion) {
            this.dataSourceVersion = dataSourceVersion;
            return this;
        }

        /**
         * <p>The 12-character lowercase hexadecimal string. This parameter is optional. Use a new identifier when you change the source, version, subdirectory, or role.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>This parameter applies only to OSS dataset IDs or oss:// inline mount addresses. Specify an authorized role within the same account. This parameter is required if the workspace policy requires you to specify a role.</p>
         * 
         * <strong>example:</strong>
         * <p>acs:ram::1234567890123456:role/oss-readonly</p>
         */
        public Builder roleArn(String roleArn) {
            this.roleArn = roleArn;
            return this;
        }

        /**
         * <p>This parameter applies only to DataSourceId. If this parameter is omitted, the entire dataset directory is mounted.</p>
         * 
         * <strong>example:</strong>
         * <p>experiments/2026</p>
         */
        public Builder sourceSubPath(String sourceSubPath) {
            this.sourceSubPath = sourceSubPath;
            return this;
        }

        /**
         * <p>This parameter is mutually exclusive with DataSourceId. Supported URI schemes include nas://, oss://, cpfs://, and bmcpfs://. Include the directory in the URI. Do not include keys, signatures, or query parameters.</p>
         * 
         * <strong>example:</strong>
         * <p>oss://example-bucket.oss-cn-hangzhou-internal.aliyuncs.com/logs/</p>
         */
        public Builder uri(String uri) {
            this.uri = uri;
            return this;
        }

        public PaiDashboardImportMountInput build() {
            return new PaiDashboardImportMountInput(this);
        } 

    } 

}
