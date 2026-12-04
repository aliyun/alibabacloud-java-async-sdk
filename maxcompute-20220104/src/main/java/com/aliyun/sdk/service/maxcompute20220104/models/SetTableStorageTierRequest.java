// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.maxcompute20220104.models;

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
 * {@link SetTableStorageTierRequest} extends {@link RequestModel}
 *
 * <p>SetTableStorageTierRequest</p>
 */
public class SetTableStorageTierRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("body")
    private java.util.List<SetTableStorageTierRequestBody> body;

    private SetTableStorageTierRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.body = builder.body;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static SetTableStorageTierRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return projectName
     */
    public String getProjectName() {
        return this.projectName;
    }

    /**
     * @return body
     */
    public java.util.List<SetTableStorageTierRequestBody> getBody() {
        return this.body;
    }

    public static final class Builder extends Request.Builder<SetTableStorageTierRequest, Builder> {
        private String projectName; 
        private java.util.List<SetTableStorageTierRequestBody> body; 

        private Builder() {
            super();
        } 

        private Builder(SetTableStorageTierRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.body = request.body;
        } 

        /**
         * <p>The name of the MaxCompute project in which to set the storage tiers.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>analytics_prod</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The list of tables or partitions for which to set the storage tiers.</p>
         */
        public Builder body(java.util.List<SetTableStorageTierRequestBody> body) {
            this.putBodyParameter("body", body);
            this.body = body;
            return this;
        }

        @Override
        public SetTableStorageTierRequest build() {
            return new SetTableStorageTierRequest(this);
        } 

    } 

    /**
     * 
     * {@link SetTableStorageTierRequest} extends {@link TeaModel}
     *
     * <p>SetTableStorageTierRequest</p>
     */
    public static class SetTableStorageTierRequestBody extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("partitionSpec")
        private String partitionSpec;

        @com.aliyun.core.annotation.NameInMap("schemaName")
        private String schemaName;

        @com.aliyun.core.annotation.NameInMap("storageTier")
        private String storageTier;

        @com.aliyun.core.annotation.NameInMap("tableName")
        private String tableName;

        private SetTableStorageTierRequestBody(Builder builder) {
            this.partitionSpec = builder.partitionSpec;
            this.schemaName = builder.schemaName;
            this.storageTier = builder.storageTier;
            this.tableName = builder.tableName;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static SetTableStorageTierRequestBody create() {
            return builder().build();
        }

        /**
         * @return partitionSpec
         */
        public String getPartitionSpec() {
            return this.partitionSpec;
        }

        /**
         * @return schemaName
         */
        public String getSchemaName() {
            return this.schemaName;
        }

        /**
         * @return storageTier
         */
        public String getStorageTier() {
            return this.storageTier;
        }

        /**
         * @return tableName
         */
        public String getTableName() {
            return this.tableName;
        }

        public static final class Builder {
            private String partitionSpec; 
            private String schemaName; 
            private String storageTier; 
            private String tableName; 

            private Builder() {
            } 

            private Builder(SetTableStorageTierRequestBody model) {
                this.partitionSpec = model.partitionSpec;
                this.schemaName = model.schemaName;
                this.storageTier = model.storageTier;
                this.tableName = model.tableName;
            } 

            /**
             * <p>The partition expression, in the format of ds=20240101/region=cn. If this parameter is not specified, the operation is performed at the table level.</p>
             * 
             * <strong>example:</strong>
             * <p>ds=20261123/region=cn</p>
             */
            public Builder partitionSpec(String partitionSpec) {
                this.partitionSpec = partitionSpec;
                return this;
            }

            /**
             * <p>The name of the schema. If this parameter is not specified, the default schema is used.</p>
             * 
             * <strong>example:</strong>
             * <p>sales</p>
             */
            public Builder schemaName(String schemaName) {
                this.schemaName = schemaName;
                return this;
            }

            /**
             * <p>The target storage tier.</p>
             * 
             * <strong>example:</strong>
             * <p>lowfrequency</p>
             */
            public Builder storageTier(String storageTier) {
                this.storageTier = storageTier;
                return this;
            }

            /**
             * <p>The name of the table.</p>
             * 
             * <strong>example:</strong>
             * <p>order_detail</p>
             */
            public Builder tableName(String tableName) {
                this.tableName = tableName;
                return this;
            }

            public SetTableStorageTierRequestBody build() {
                return new SetTableStorageTierRequestBody(this);
            } 

        } 

    }
}
