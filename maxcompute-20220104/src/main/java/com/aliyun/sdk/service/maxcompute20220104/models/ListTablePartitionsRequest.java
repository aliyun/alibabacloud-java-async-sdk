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
 * {@link ListTablePartitionsRequest} extends {@link RequestModel}
 *
 * <p>ListTablePartitionsRequest</p>
 */
public class ListTablePartitionsRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("projectName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String projectName;

    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("tableName")
    @com.aliyun.core.annotation.Validation(required = true)
    private String tableName;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("marker")
    private String marker;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("maxItem")
    private Integer maxItem;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partitionSpec")
    private String partitionSpec;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schemaName")
    private String schemaName;

    private ListTablePartitionsRequest(Builder builder) {
        super(builder);
        this.projectName = builder.projectName;
        this.tableName = builder.tableName;
        this.marker = builder.marker;
        this.maxItem = builder.maxItem;
        this.partitionSpec = builder.partitionSpec;
        this.schemaName = builder.schemaName;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListTablePartitionsRequest create() {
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
     * @return tableName
     */
    public String getTableName() {
        return this.tableName;
    }

    /**
     * @return marker
     */
    public String getMarker() {
        return this.marker;
    }

    /**
     * @return maxItem
     */
    public Integer getMaxItem() {
        return this.maxItem;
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

    public static final class Builder extends Request.Builder<ListTablePartitionsRequest, Builder> {
        private String projectName; 
        private String tableName; 
        private String marker; 
        private Integer maxItem; 
        private String partitionSpec; 
        private String schemaName; 

        private Builder() {
            super();
        } 

        private Builder(ListTablePartitionsRequest request) {
            super(request);
            this.projectName = request.projectName;
            this.tableName = request.tableName;
            this.marker = request.marker;
            this.maxItem = request.maxItem;
            this.partitionSpec = request.partitionSpec;
            this.schemaName = request.schemaName;
        } 

        /**
         * <p>The name of the target MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder projectName(String projectName) {
            this.putPathParameter("projectName", projectName);
            this.projectName = projectName;
            return this;
        }

        /**
         * <p>The name of the target table.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_table</p>
         */
        public Builder tableName(String tableName) {
            this.putPathParameter("tableName", tableName);
            this.tableName = tableName;
            return this;
        }

        /**
         * <p>The pagination cursor. Pass the marker from the previous response to query the next page.</p>
         * 
         * <strong>example:</strong>
         * <p>example_next_marker</p>
         */
        public Builder marker(String marker) {
            this.putQueryParameter("marker", marker);
            this.marker = marker;
            return this;
        }

        /**
         * <p>The maximum number of entries to return per page. Default value: 10.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder maxItem(Integer maxItem) {
            this.putQueryParameter("maxItem", maxItem);
            this.maxItem = maxItem;
            return this;
        }

        /**
         * <p>The partition specification.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20261101</p>
         */
        public Builder partitionSpec(String partitionSpec) {
            this.putQueryParameter("partitionSpec", partitionSpec);
            this.partitionSpec = partitionSpec;
            return this;
        }

        /**
         * <p>The name of the target schema.</p>
         * 
         * <strong>example:</strong>
         * <p>example_schema</p>
         */
        public Builder schemaName(String schemaName) {
            this.putQueryParameter("schemaName", schemaName);
            this.schemaName = schemaName;
            return this;
        }

        @Override
        public ListTablePartitionsRequest build() {
            return new ListTablePartitionsRequest(this);
        } 

    } 

}
