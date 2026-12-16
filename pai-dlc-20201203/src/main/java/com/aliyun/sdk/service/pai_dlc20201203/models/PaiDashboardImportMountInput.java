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
    @com.aliyun.core.annotation.Validation(required = true)
    private String dataSourceId;

    @com.aliyun.core.annotation.NameInMap("DataSourceVersion")
    private String dataSourceVersion;

    @com.aliyun.core.annotation.NameInMap("Id")
    private String id;

    @com.aliyun.core.annotation.NameInMap("SourceSubPath")
    private String sourceSubPath;

    private PaiDashboardImportMountInput(Builder builder) {
        this.dataSourceId = builder.dataSourceId;
        this.dataSourceVersion = builder.dataSourceVersion;
        this.id = builder.id;
        this.sourceSubPath = builder.sourceSubPath;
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
     * @return sourceSubPath
     */
    public String getSourceSubPath() {
        return this.sourceSubPath;
    }

    public static final class Builder {
        private String dataSourceId; 
        private String dataSourceVersion; 
        private String id; 
        private String sourceSubPath; 

        private Builder() {
        } 

        private Builder(PaiDashboardImportMountInput model) {
            this.dataSourceId = model.dataSourceId;
            this.dataSourceVersion = model.dataSourceVersion;
            this.id = model.id;
            this.sourceSubPath = model.sourceSubPath;
        } 

        /**
         * <p>The dataset ID of the current workspace.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>d-example</p>
         */
        public Builder dataSourceId(String dataSourceId) {
            this.dataSourceId = dataSourceId;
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
         * <p>A 12-character lowercase hexadecimal string. It can be omitted. Use a new identifier when changing the dataset, version, or subdirectory.</p>
         * 
         * <strong>example:</strong>
         * <p>a1b2c3d4e5f6</p>
         */
        public Builder id(String id) {
            this.id = id;
            return this;
        }

        /**
         * <p>If omitted, the entire dataset directory is mounted.</p>
         * 
         * <strong>example:</strong>
         * <p>experiments/2026</p>
         */
        public Builder sourceSubPath(String sourceSubPath) {
            this.sourceSubPath = sourceSubPath;
            return this;
        }

        public PaiDashboardImportMountInput build() {
            return new PaiDashboardImportMountInput(this);
        } 

    } 

}
