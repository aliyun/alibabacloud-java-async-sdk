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
 * {@link QueryParentTunnelMetricRequest} extends {@link RequestModel}
 *
 * <p>QueryParentTunnelMetricRequest</p>
 */
public class QueryParentTunnelMetricRequest extends Request {
    @com.aliyun.core.annotation.Path
    @com.aliyun.core.annotation.NameInMap("metric")
    @com.aliyun.core.annotation.Validation(required = true)
    private String metric;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("groupList")
    private java.util.List<String> groupList;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("interval")
    private Long interval;

    @com.aliyun.core.annotation.Body
    @com.aliyun.core.annotation.NameInMap("parentQuotaNickname")
    private String parentQuotaNickname;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    @com.aliyun.core.annotation.Validation(required = true)
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("strategy")
    private String strategy;

    private QueryParentTunnelMetricRequest(Builder builder) {
        super(builder);
        this.metric = builder.metric;
        this.groupList = builder.groupList;
        this.interval = builder.interval;
        this.parentQuotaNickname = builder.parentQuotaNickname;
        this.endTime = builder.endTime;
        this.startTime = builder.startTime;
        this.strategy = builder.strategy;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static QueryParentTunnelMetricRequest create() {
        return builder().build();
    }

@Override
    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return metric
     */
    public String getMetric() {
        return this.metric;
    }

    /**
     * @return groupList
     */
    public java.util.List<String> getGroupList() {
        return this.groupList;
    }

    /**
     * @return interval
     */
    public Long getInterval() {
        return this.interval;
    }

    /**
     * @return parentQuotaNickname
     */
    public String getParentQuotaNickname() {
        return this.parentQuotaNickname;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return strategy
     */
    public String getStrategy() {
        return this.strategy;
    }

    public static final class Builder extends Request.Builder<QueryParentTunnelMetricRequest, Builder> {
        private String metric; 
        private java.util.List<String> groupList; 
        private Long interval; 
        private String parentQuotaNickname; 
        private Long endTime; 
        private Long startTime; 
        private String strategy; 

        private Builder() {
            super();
        } 

        private Builder(QueryParentTunnelMetricRequest request) {
            super(request);
            this.metric = request.metric;
            this.groupList = request.groupList;
            this.interval = request.interval;
            this.parentQuotaNickname = request.parentQuotaNickname;
            this.endTime = request.endTime;
            this.startTime = request.startTime;
            this.strategy = request.strategy;
        } 

        /**
         * <p>The name of the metric. A value of slot_usage indicates the slot usage, and a value of slot_max indicates the slot limit.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>slot_usage</p>
         */
        public Builder metric(String metric) {
            this.putPathParameter("metric", metric);
            this.metric = metric;
            return this;
        }

        /**
         * <p>The list of grouping dimensions. Supported values are quota and project. The project dimension is only applicable to the slot usage of the default Tunnel.</p>
         */
        public Builder groupList(java.util.List<String> groupList) {
            this.putBodyParameter("groupList", groupList);
            this.groupList = groupList;
            return this;
        }

        /**
         * <p>The sampling interval in seconds. Valid values: 60, 300, and 900. If this parameter is explicitly specified, the maximum query span is 3 days. If this parameter is omitted, the interval is automatically selected based on the duration.</p>
         * 
         * <strong>example:</strong>
         * <p>60</p>
         */
        public Builder interval(Long interval) {
            this.putBodyParameter("interval", interval);
            this.interval = interval;
            return this;
        }

        /**
         * <p>The level-1 Tunnel quota selection. Set this parameter to default to query the default Tunnel. If this parameter is omitted, the summary of exclusive Tunnels is queried.</p>
         * 
         * <strong>example:</strong>
         * <p>default</p>
         */
        public Builder parentQuotaNickname(String parentQuotaNickname) {
            this.putBodyParameter("parentQuotaNickname", parentQuotaNickname);
            this.parentQuotaNickname = parentQuotaNickname;
            return this;
        }

        /**
         * <p>The end time of the query, represented as a UNIX timestamp in seconds. The value must be greater than startTime.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1767229200</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The start time of the query, represented as a UNIX timestamp in seconds. The maximum query span is 7 days.</p>
         * <p>This parameter is required.</p>
         * 
         * <strong>example:</strong>
         * <p>1767225600</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The aggregation method within the sampling window. Valid values:</p>
         * <ul>
         * <li>max: the maximum value.</li>
         * <li>avg: the average value.
         * Default value: max.</li>
         * </ul>
         * 
         * <strong>example:</strong>
         * <p>max</p>
         */
        public Builder strategy(String strategy) {
            this.putQueryParameter("strategy", strategy);
            this.strategy = strategy;
            return this;
        }

        @Override
        public QueryParentTunnelMetricRequest build() {
            return new QueryParentTunnelMetricRequest(this);
        } 

    } 

}
