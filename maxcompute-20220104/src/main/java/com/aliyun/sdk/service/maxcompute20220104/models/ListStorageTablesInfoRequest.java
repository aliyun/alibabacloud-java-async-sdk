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
 * {@link ListStorageTablesInfoRequest} extends {@link RequestModel}
 *
 * <p>ListStorageTablesInfoRequest</p>
 */
public class ListStorageTablesInfoRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("project")
    @com.aliyun.core.annotation.Validation(required = true)
    private String project;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("ascOrder")
    private Boolean ascOrder;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("date")
    @com.aliyun.core.annotation.Validation(required = true)
    private String date;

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
    @com.aliyun.core.annotation.NameInMap("recentDays")
    private Integer recentDays;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("region")
    private String region;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("schema")
    private String schema;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tablePrefix")
    private String tablePrefix;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("tenantId")
    private String tenantId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("types")
    private java.util.List<String> types;

    private ListStorageTablesInfoRequest(Builder builder) {
        super(builder);
        this.project = builder.project;
        this.ascOrder = builder.ascOrder;
        this.date = builder.date;
        this.orderColumn = builder.orderColumn;
        this.pageNumber = builder.pageNumber;
        this.pageSize = builder.pageSize;
        this.recentDays = builder.recentDays;
        this.region = builder.region;
        this.schema = builder.schema;
        this.tablePrefix = builder.tablePrefix;
        this.tenantId = builder.tenantId;
        this.types = builder.types;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListStorageTablesInfoRequest create() {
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
     * @return date
     */
    public String getDate() {
        return this.date;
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
     * @return recentDays
     */
    public Integer getRecentDays() {
        return this.recentDays;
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
     * @return tablePrefix
     */
    public String getTablePrefix() {
        return this.tablePrefix;
    }

    /**
     * @return tenantId
     */
    public String getTenantId() {
        return this.tenantId;
    }

    /**
     * @return types
     */
    public java.util.List<String> getTypes() {
        return this.types;
    }

    public static final class Builder extends Request.Builder<ListStorageTablesInfoRequest, Builder> {
        private String project; 
        private Boolean ascOrder; 
        private String date; 
        private String orderColumn; 
        private Long pageNumber; 
        private Long pageSize; 
        private Integer recentDays; 
        private String region; 
        private String schema; 
        private String tablePrefix; 
        private String tenantId; 
        private java.util.List<String> types; 

        private Builder() {
            super();
        } 

        private Builder(ListStorageTablesInfoRequest request) {
            super(request);
            this.project = request.project;
            this.ascOrder = request.ascOrder;
            this.date = request.date;
            this.orderColumn = request.orderColumn;
            this.pageNumber = request.pageNumber;
            this.pageSize = request.pageSize;
            this.recentDays = request.recentDays;
            this.region = request.region;
            this.schema = request.schema;
            this.tablePrefix = request.tablePrefix;
            this.tenantId = request.tenantId;
            this.types = request.types;
        } 

        /**
         * <p>The name of the MaxCompute project.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>odps_project</p>
         */
        public Builder project(String project) {
            this.putPathParameter("project", project);
            this.project = project;
            return this;
        }

        /**
         * <p>Specifies whether to sort the results in ascending order when orderColumn is specified. A value of true indicates ascending order, and a value of false indicates descending order. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder ascOrder(Boolean ascOrder) {
            this.putQueryParameter("ascOrder", ascOrder);
            this.ascOrder = ascOrder;
            return this;
        }

        /**
         * <p>The statistical snapshot date. The format is yyyyMMdd. The date must be earlier than the current day.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>20251125</p>
         */
        public Builder date(String date) {
            this.putQueryParameter("date", date);
            this.date = date;
            return this;
        }

        /**
         * <p>The field used for sorting. Valid values: totalStorageFileCount, totalStorage, standardStorageFileCount, standardStorage, longTermStorageFileCount, longTermStorage, lowFreqStorageFileCount, lowFreqStorage, totalFrequency, and totalInputAmount. If this parameter is not specified, no sorting is applied.</p>
         * 
         * <strong>example:</strong>
         * <p>totalStorage</p>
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
         * <p>The number of entries per page. Default value: 10. Maximum value: 100. If the value exceeds 100, it is processed as 100.</p>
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
         * <p>The number of days to look back for calculating the total storage change rate. The value must be greater than 0. Default value: 1. For example, a value of 7 indicates that the storage usage on the statistical date is compared with the snapshot from 7 days ago.</p>
         * 
         * <strong>example:</strong>
         * <p>7</p>
         */
        public Builder recentDays(Integer recentDays) {
            this.putQueryParameter("recentDays", recentDays);
            this.recentDays = recentDays;
            return this;
        }

        /**
         * <p>The region ID.</p>
         * 
         * <strong>example:</strong>
         * <p>cn-beijing</p>
         */
        public Builder region(String region) {
            this.putQueryParameter("region", region);
            this.region = region;
            return this;
        }

        /**
         * <p>The name of the schema to query. If this parameter is not specified, the default schema is queried.</p>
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
         * <p>The table name prefix used to filter tables by name. For example, sales matches tables whose names start with sales.</p>
         * 
         * <strong>example:</strong>
         * <p>sales</p>
         */
        public Builder tablePrefix(String tablePrefix) {
            this.putQueryParameter("tablePrefix", tablePrefix);
            this.tablePrefix = tablePrefix;
            return this;
        }

        /**
         * <p>The tenant ID. You can view the tenant ID by logging on to the MaxCompute console and choosing <strong>Tenant Management</strong> &gt; <strong>Tenant Properties</strong> in the left-side navigation pane.</p>
         * 
         * <strong>example:</strong>
         * <p>28074710977****</p>
         */
        public Builder tenantId(String tenantId) {
            this.putQueryParameter("tenantId", tenantId);
            this.tenantId = tenantId;
            return this;
        }

        /**
         * <p>The storage type filter. Valid values:</p>
         * <ul>
         * <li>standardStorage: standard storage</li>
         * <li>lowFreqStorage: infrequent access storage</li>
         * <li>longTermStorage: long-term storage</li>
         * <li>mixedStorage: mixed storage
         * If this parameter is not specified, tables are not filtered by storage type.</li>
         * </ul>
         */
        public Builder types(java.util.List<String> types) {
            String typesShrink = shrink(types, "types", "simple");
            this.putQueryParameter("types", typesShrink);
            this.types = types;
            return this;
        }

        @Override
        public ListStorageTablesInfoRequest build() {
            return new ListStorageTablesInfoRequest(this);
        } 

    } 

}
