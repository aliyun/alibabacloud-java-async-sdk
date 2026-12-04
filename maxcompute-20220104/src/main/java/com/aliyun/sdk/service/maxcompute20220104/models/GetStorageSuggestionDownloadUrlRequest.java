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
 * {@link GetStorageSuggestionDownloadUrlRequest} extends {@link RequestModel}
 *
 * <p>GetStorageSuggestionDownloadUrlRequest</p>
 */
public class GetStorageSuggestionDownloadUrlRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ascOrder")
    private Boolean ascOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLongTerm")
    private Integer dayToLongTerm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLowFrequency")
    private Integer dayToLowFrequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("orderColumn")
    private String orderColumn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partition")
    private String partition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("suggestType")
    private String suggestType;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("table")
    private String table;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("useVpcEndpoint")
    private Boolean useVpcEndpoint;

    private GetStorageSuggestionDownloadUrlRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.ascOrder = builder.ascOrder;
        this.dayToLongTerm = builder.dayToLongTerm;
        this.dayToLowFrequency = builder.dayToLowFrequency;
        this.orderColumn = builder.orderColumn;
        this.partition = builder.partition;
        this.schema = builder.schema;
        this.suggestType = builder.suggestType;
        this.table = builder.table;
        this.type = builder.type;
        this.useVpcEndpoint = builder.useVpcEndpoint;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionDownloadUrlRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return project
     */
    public String getProject() {
        return this.project;
    }

    /**
     * @return ascOrder
     */
    public Boolean getAscOrder() {
        return this.ascOrder;
    }

    /**
     * @return dayToLongTerm
     */
    public Integer getDayToLongTerm() {
        return this.dayToLongTerm;
    }

    /**
     * @return dayToLowFrequency
     */
    public Integer getDayToLowFrequency() {
        return this.dayToLowFrequency;
    }

    /**
     * @return orderColumn
     */
    public String getOrderColumn() {
        return this.orderColumn;
    }

    /**
     * @return partition
     */
    public String getPartition() {
        return this.partition;
    }

    /**
     * @return schema
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * @return suggestType
     */
    public String getSuggestType() {
        return this.suggestType;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    /**
     * @return useVpcEndpoint
     */
    public Boolean getUseVpcEndpoint() {
        return this.useVpcEndpoint;
    }

    public static final class Builder extends Request.Builder<GetStorageSuggestionDownloadUrlRequest, Builder> {
        private String project; 
        private Boolean ascOrder; 
        private Integer dayToLongTerm; 
        private Integer dayToLowFrequency; 
        private String orderColumn; 
        private String partition; 
        private String schema; 
        private String suggestType; 
        private String table; 
        private String type; 
        private Boolean useVpcEndpoint; 

        private Builder() {
            super();
        } 

        private Builder(GetStorageSuggestionDownloadUrlRequest request) {
            super(request);
            this.project = request.project;
            this.ascOrder = request.ascOrder;
            this.dayToLongTerm = request.dayToLongTerm;
            this.dayToLowFrequency = request.dayToLowFrequency;
            this.orderColumn = request.orderColumn;
            this.partition = request.partition;
            this.schema = request.schema;
            this.suggestType = request.suggestType;
            this.table = request.table;
            this.type = request.type;
            this.useVpcEndpoint = request.useVpcEndpoint;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>example_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies whether to sort the results in ascending order based on the specified field. Default value: false, which indicates descending order.</p>
         */
        public Builder ascOrder(Boolean ascOrder) {
            this.putQueryParameter("ascOrder", ascOrder);
            this.ascOrder = ascOrder;
            return this;
        }

        /**
         * <p>The number of days of inactivity before data is transitioned to long-term storage. A value of -1 indicates that this rule is disabled. If both thresholds are set to -1, platform suggestions are exported.</p>
         * 
         * <strong>example:</strong>
         * <p>180</p>
         */
        public Builder dayToLongTerm(Integer dayToLongTerm) {
            this.putQueryParameter("dayToLongTerm", dayToLongTerm);
            this.dayToLongTerm = dayToLongTerm;
            return this;
        }

        /**
         * <p>The number of days of inactivity before data is transitioned to low-frequency storage. A value of -1 indicates that this rule is disabled. If both rules are enabled, the long-term threshold must be greater than the low-frequency threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder dayToLowFrequency(Integer dayToLowFrequency) {
            this.putQueryParameter("dayToLowFrequency", dayToLowFrequency);
            this.dayToLowFrequency = dayToLowFrequency;
            return this;
        }

        /**
         * <p>The field used for sorting. Default value: savedPrice. Platform suggestions can be sorted by size, price, suggestedPrice, savedPrice, lastAccessTime, or createTime.</p>
         * 
         * <strong>example:</strong>
         * <p>savedPrice</p>
         */
        public Builder orderColumn(String orderColumn) {
            this.putQueryParameter("orderColumn", orderColumn);
            this.orderColumn = orderColumn;
            return this;
        }

        /**
         * <p>The prefix of the partition name or partition expression. If omitted, all partitions are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>ds=20260101</p>
         */
        public Builder partition(String partition) {
            this.putQueryParameter("partition", partition);
            this.partition = partition;
            return this;
        }

        /**
         * <p>The schema to which the table belongs. Default value: default.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder schema(String schema) {
            this.putQueryParameter("schema", schema);
            this.schema = schema;
            return this;
        }

        /**
         * <p>The suggested storage type. Valid values: standard, lowfrequency, and longterm.</p>
         * 
         * <strong>example:</strong>
         * <p>lowfrequency</p>
         */
        public Builder suggestType(String suggestType) {
            this.putQueryParameter("suggestType", suggestType);
            this.suggestType = suggestType;
            return this;
        }

        /**
         * <p>The prefix of the table name. If omitted, all tables are queried.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("table", table);
            this.table = table;
            return this;
        }

        /**
         * <p>The current storage type. Valid values: standard, lowfrequency, and longterm.</p>
         * 
         * <strong>example:</strong>
         * <p>standard</p>
         */
        public Builder type(String type) {
            this.putQueryParameter("type", type);
            this.type = type;
            return this;
        }

        /**
         * <p>Specifies whether to return an OSS download URL that uses a VPC endpoint. Default value: false.</p>
         */
        public Builder useVpcEndpoint(Boolean useVpcEndpoint) {
            this.putQueryParameter("useVpcEndpoint", useVpcEndpoint);
            this.useVpcEndpoint = useVpcEndpoint;
            return this;
        }

        @Override
        public GetStorageSuggestionDownloadUrlRequest build() {
            return new GetStorageSuggestionDownloadUrlRequest(this);
        } 

    } 

}
