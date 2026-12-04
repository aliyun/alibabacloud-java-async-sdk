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
 * {@link GetStorageSuggestionEstimateInfoRequest} extends {@link RequestModel}
 *
 * <p>GetStorageSuggestionEstimateInfoRequest</p>
 */
public class GetStorageSuggestionEstimateInfoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ascOrder")
    private Boolean ascOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLongTerm")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dayToLongTerm;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("dayToLowFrequency")
    @com.aliyun.core.annotation.Validation(required = true)
    private Integer dayToLowFrequency;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("orderColumn")
    private String orderColumn;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageNumber")
    private Long pageNumber;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("pageSize")
    private Long pageSize;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("partition")
    private String partition;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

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
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("type")
    private String type;

    private GetStorageSuggestionEstimateInfoRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.ascOrder = builder.ascOrder;
        this.dayToLongTerm = builder.dayToLongTerm;
        this.dayToLowFrequency = builder.dayToLowFrequency;
        this.orderColumn = builder.orderColumn;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.partition = builder.partition;
        this.region = builder.region;
        this.schema = builder.schema;
        this.suggestType = builder.suggestType;
        this.table = builder.table;
        this.tenantId = builder.tenantId;
        this.type = builder.type;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static GetStorageSuggestionEstimateInfoRequest create() {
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
     * @return pageNumber
     */
    public Long getPageNumber() {
        return this.pageNumber;
    }

    /**
     * @return pageSize
     */
    public Long getPageSize() {
        return this.pageSize;
    }

    /**
     * @return partition
     */
    public String getPartition() {
        return this.partition;
    }

    /**
     * @return region
     */
    public String getRegion() {
        return this.region;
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
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return type
     */
    public String getType() {
        return this.type;
    }

    public static final class Builder extends Request.Builder<GetStorageSuggestionEstimateInfoRequest, Builder> {
        private String project; 
        private Boolean ascOrder; 
        private Integer dayToLongTerm; 
        private Integer dayToLowFrequency; 
        private String orderColumn; 
        private Long pageNumber; 
        private Long pageSize; 
        private String partition; 
        private String region; 
        private String schema; 
        private String suggestType; 
        private String table; 
        private String tenantId; 
        private String type; 

        private Builder() {
            super();
        } 

        private Builder(GetStorageSuggestionEstimateInfoRequest request) {
            super(request);
            this.project = request.project;
            this.ascOrder = request.ascOrder;
            this.dayToLongTerm = request.dayToLongTerm;
            this.dayToLowFrequency = request.dayToLowFrequency;
            this.orderColumn = request.orderColumn;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.partition = request.partition;
            this.region = request.region;
            this.schema = request.schema;
            this.suggestType = request.suggestType;
            this.table = request.table;
            this.tenantId = request.tenantId;
            this.type = request.type;
        } 

        /**
         * <p>The MaxCompute project name.</p>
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
         * <p>The number of days of inactivity before data is transitioned to long-term storage. A value of -1 indicates that this rule is disabled. At least one rule must be enabled for estimation.</p>
         * <p>This parameter is required.</p>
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
         * <p>The number of days of inactivity before data is transitioned to infrequent access storage. A value of -1 indicates that this rule is disabled. If both rules are enabled, the long-term threshold must be greater than the infrequent access threshold.</p>
         * <p>This parameter is required.</p>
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
         * <p>The field used for sorting. Valid values: size, price, suggestedPrice, savedPrice, lastAccessTime, createTime, inputAmount, inputAmountFrequency, inputAmountPrice, suggestedInputAmountPrice, inputAmountCostPrice, and totalSavedPrice. Default value: savedPrice.</p>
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
         * <p>The page number. Pages start from 1. Default value: 1.</p>
         * 
         * <strong>example:</strong>
         * <p>1</p>
         */
        public Builder pageNumber(Long pageNumber) {
            this.putQueryParameter("pageNumber", pageNumber);
            this.pageNumber = pageNumber;
            return this;
        }

        /**
         * <p>The number of records to return per page. Default value: 10. Maximum value: 100.</p>
         * 
         * <strong>example:</strong>
         * <p>10</p>
         */
        public Builder pageSize(Long pageSize) {
            this.putQueryParameter("pageSize", pageSize);
            this.pageSize = pageSize;
            return this;
        }

        /**
         * <p>The partition name or partition expression prefix. If omitted, all partitions are queried.</p>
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
         * <p>The MaxCompute region ID. If omitted, the region in the request context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-hangzhou</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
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
         * <p>The recommended storage type. Valid values: standard, lowfrequency, and longterm.</p>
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
         * <p>The table name prefix. If omitted, all tables are queried.</p>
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
         * <p>The MaxCompute tenant ID. If omitted, the tenant in the request context is used.</p>
         * 
         * <strong>example:</strong>
         * <p>1234567890123456</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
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

        @Override
        public GetStorageSuggestionEstimateInfoRequest build() {
            return new GetStorageSuggestionEstimateInfoRequest(this);
        } 

    } 

}
