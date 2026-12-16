// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.websitebuild20250429.models;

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
 * {@link AggregateAppDatabaseRecordsRequest} extends {@link RequestModel}
 *
 * <p>AggregateAppDatabaseRecordsRequest</p>
 */
public class AggregateAppDatabaseRecordsRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("BizId")
    private String bizId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("DistinctField")
    private String distinctField;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Filters")
    private java.util.List<java.util.Map<String, ?>> filters;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("GroupBy")
    private java.util.List<String> groupBy;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("IncludeDeleted")
    private Boolean includeDeleted;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Limit")
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Metrics")
    private java.util.List<java.util.Map<String, ?>> metrics;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Mode")
    private String mode;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("Table")
    private String table;

    private AggregateAppDatabaseRecordsRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.bizId = builder.bizId;
        this.distinctField = builder.distinctField;
        this.filters = builder.filters;
        this.groupBy = builder.groupBy;
        this.includeDeleted = builder.includeDeleted;
        this.limit = builder.limit;
        this.metrics = builder.metrics;
        this.mode = builder.mode;
        this.table = builder.table;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static AggregateAppDatabaseRecordsRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return regionId
     */
    public String getRegionId() {
        return this.regionId;
    }

    /**
     * @return bizId
     */
    public String getBizId() {
        return this.bizId;
    }

    /**
     * @return distinctField
     */
    public String getDistinctField() {
        return this.distinctField;
    }

    /**
     * @return filters
     */
    public java.util.List<java.util.Map<String, ?>> getFilters() {
        return this.filters;
    }

    /**
     * @return groupBy
     */
    public java.util.List<String> getGroupBy() {
        return this.groupBy;
    }

    /**
     * @return includeDeleted
     */
    public Boolean getIncludeDeleted() {
        return this.includeDeleted;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return metrics
     */
    public java.util.List<java.util.Map<String, ?>> getMetrics() {
        return this.metrics;
    }

    /**
     * @return mode
     */
    public String getMode() {
        return this.mode;
    }

    /**
     * @return table
     */
    public String getTable() {
        return this.table;
    }

    public static final class Builder extends Request.Builder<AggregateAppDatabaseRecordsRequest, Builder> {
        private String regionId; 
        private String bizId; 
        private String distinctField; 
        private java.util.List<java.util.Map<String, ?>> filters; 
        private java.util.List<String> groupBy; 
        private Boolean includeDeleted; 
        private Integer limit; 
        private java.util.List<java.util.Map<String, ?>> metrics; 
        private String mode; 
        private String table; 

        private Builder() {
            super();
        } 

        private Builder(AggregateAppDatabaseRecordsRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.bizId = request.bizId;
            this.distinctField = request.distinctField;
            this.filters = request.filters;
            this.groupBy = request.groupBy;
            this.includeDeleted = request.includeDeleted;
            this.limit = request.limit;
            this.metrics = request.metrics;
            this.mode = request.mode;
            this.table = request.table;
        } 

        /**
         * RegionId.
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The business ID of the target site. Specify a site that the current account has permissions to manage and for which standard CMS is initialized.</p>
         * 
         * <strong>example:</strong>
         * <p>WS20261215090000000001</p>
         */
        public Builder bizId(String bizId) {
            this.putQueryParameter("BizId", bizId);
            this.bizId = bizId;
            return this;
        }

        /**
         * <p>The name of the field used to query distinct values. This parameter applies only to the distinct_values mode.</p>
         * 
         * <strong>example:</strong>
         * <p>status</p>
         */
        public Builder distinctField(String distinctField) {
            this.putQueryParameter("DistinctField", distinctField);
            this.distinctField = distinctField;
            return this;
        }

        /**
         * <p>The list of filter conditions. Each condition specifies a field (Field), an operator (Op), and a comparison value (Value).</p>
         */
        public Builder filters(java.util.List<java.util.Map<String, ?>> filters) {
            String filtersShrink = shrink(filters, "Filters", "json");
            this.putQueryParameter("Filters", filtersShrink);
            this.filters = filters;
            return this;
        }

        /**
         * <p>The list of grouping fields. You can specify up to two fields. This parameter is used only in group_agg mode.</p>
         */
        public Builder groupBy(java.util.List<String> groupBy) {
            String groupByShrink = shrink(groupBy, "GroupBy", "json");
            this.putQueryParameter("GroupBy", groupByShrink);
            this.groupBy = groupBy;
            return this;
        }

        /**
         * <p>Specifies whether to include soft-deleted primary records. Default value: false.</p>
         * 
         * <strong>example:</strong>
         * <p>false</p>
         */
        public Builder includeDeleted(Boolean includeDeleted) {
            this.putQueryParameter("IncludeDeleted", includeDeleted);
            this.includeDeleted = includeDeleted;
            return this;
        }

        /**
         * <p>The maximum number of rows to return in the aggregation results. Maximum value: 2000.</p>
         * 
         * <strong>example:</strong>
         * <p>100</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("Limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The list of aggregation metrics. The Op parameter supports count, min, and max. The Field parameter specifies the field to be aggregated, and the Alias parameter specifies the name of the result column.</p>
         */
        public Builder metrics(java.util.List<java.util.Map<String, ?>> metrics) {
            String metricsShrink = shrink(metrics, "Metrics", "json");
            this.putQueryParameter("Metrics", metricsShrink);
            this.metrics = metrics;
            return this;
        }

        /**
         * <p>The statistical method. Valid values:</p>
         * <ul>
         * <li>group_agg: Performs grouping and aggregation by field.</li>
         * <li>distinct_values: Queries values to deduplicate.</li>
         * <li>jsonb_specs_summary: Summarizes product specifications.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>group_agg</p>
         */
        public Builder mode(String mode) {
            this.putQueryParameter("Mode", mode);
            this.mode = mode;
            return this;
        }

        /**
         * <p>The name of the site content table. Use lowercase letters for the table name. The valid values depend on the operation. For example, products represents products.</p>
         * 
         * <strong>example:</strong>
         * <p>products</p>
         */
        public Builder table(String table) {
            this.putQueryParameter("Table", table);
            this.table = table;
            return this;
        }

        @Override
        public AggregateAppDatabaseRecordsRequest build() {
            return new AggregateAppDatabaseRecordsRequest(this);
        } 

    } 

}
