// This file is auto-generated, don't edit it. Thanks.
package com.aliyun.sdk.service.cms20240330.models;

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
 * {@link DescribeMetricDataForAlertPreviewRequest} extends {@link RequestModel}
 *
 * <p>DescribeMetricDataForAlertPreviewRequest</p>
 */
public class DescribeMetricDataForAlertPreviewRequest extends Request {
    @com.aliyun.core.annotation.Host
    @com.aliyun.core.annotation.NameInMap("RegionId")
    private String regionId;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("comparator")
    private String comparator;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("conditionConfig")
    private String conditionConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("datasource")
    private String datasource;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("datasourceConfig")
    private String datasourceConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("direction")
    private String direction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("endTime")
    private Long endTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("forecastHorizonSecs")
    private Integer forecastHorizonSecs;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("limit")
    private Integer limit;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("previewAction")
    private String previewAction;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("query")
    private String query;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("queryConfig")
    private String queryConfig;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("queryIndex")
    private Integer queryIndex;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("startTime")
    private Long startTime;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("threshold")
    private Double threshold;

    @com.aliyun.core.annotation.Query
    @com.aliyun.core.annotation.NameInMap("workspace")
    private String workspace;

    private DescribeMetricDataForAlertPreviewRequest(Builder builder) {
        super(builder);
        this.regionId = builder.regionId;
        this.comparator = builder.comparator;
        this.conditionConfig = builder.conditionConfig;
        this.datasource = builder.datasource;
        this.datasourceConfig = builder.datasourceConfig;
        this.direction = builder.direction;
        this.endTime = builder.endTime;
        this.forecastHorizonSecs = builder.forecastHorizonSecs;
        this.limit = builder.limit;
        this.previewAction = builder.previewAction;
        this.query = builder.query;
        this.queryConfig = builder.queryConfig;
        this.queryIndex = builder.queryIndex;
        this.startTime = builder.startTime;
        this.threshold = builder.threshold;
        this.workspace = builder.workspace;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static DescribeMetricDataForAlertPreviewRequest create() {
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
     * @return comparator
     */
    public String getComparator() {
        return this.comparator;
    }

    /**
     * @return conditionConfig
     */
    public String getConditionConfig() {
        return this.conditionConfig;
    }

    /**
     * @return datasource
     */
    public String getDatasource() {
        return this.datasource;
    }

    /**
     * @return datasourceConfig
     */
    public String getDatasourceConfig() {
        return this.datasourceConfig;
    }

    /**
     * @return direction
     */
    public String getDirection() {
        return this.direction;
    }

    /**
     * @return endTime
     */
    public Long getEndTime() {
        return this.endTime;
    }

    /**
     * @return forecastHorizonSecs
     */
    public Integer getForecastHorizonSecs() {
        return this.forecastHorizonSecs;
    }

    /**
     * @return limit
     */
    public Integer getLimit() {
        return this.limit;
    }

    /**
     * @return previewAction
     */
    public String getPreviewAction() {
        return this.previewAction;
    }

    /**
     * @return query
     */
    public String getQuery() {
        return this.query;
    }

    /**
     * @return queryConfig
     */
    public String getQueryConfig() {
        return this.queryConfig;
    }

    /**
     * @return queryIndex
     */
    public Integer getQueryIndex() {
        return this.queryIndex;
    }

    /**
     * @return startTime
     */
    public Long getStartTime() {
        return this.startTime;
    }

    /**
     * @return threshold
     */
    public Double getThreshold() {
        return this.threshold;
    }

    /**
     * @return workspace
     */
    public String getWorkspace() {
        return this.workspace;
    }

    public static final class Builder extends Request.Builder<DescribeMetricDataForAlertPreviewRequest, Builder> {
        private String regionId; 
        private String comparator; 
        private String conditionConfig; 
        private String datasource; 
        private String datasourceConfig; 
        private String direction; 
        private Long endTime; 
        private Integer forecastHorizonSecs; 
        private Integer limit; 
        private String previewAction; 
        private String query; 
        private String queryConfig; 
        private Integer queryIndex; 
        private Long startTime; 
        private Double threshold; 
        private String workspace; 

        private Builder() {
            super();
        } 

        private Builder(DescribeMetricDataForAlertPreviewRequest request) {
            super(request);
            this.regionId = request.regionId;
            this.comparator = request.comparator;
            this.conditionConfig = request.conditionConfig;
            this.datasource = request.datasource;
            this.datasourceConfig = request.datasourceConfig;
            this.direction = request.direction;
            this.endTime = request.endTime;
            this.forecastHorizonSecs = request.forecastHorizonSecs;
            this.limit = request.limit;
            this.previewAction = request.previewAction;
            this.query = request.query;
            this.queryConfig = request.queryConfig;
            this.queryIndex = request.queryIndex;
            this.startTime = request.startTime;
            this.threshold = request.threshold;
            this.workspace = request.workspace;
        } 

        /**
         * <p>This parameter is required.</p>
         */
        public Builder regionId(String regionId) {
            this.putHostParameter("RegionId", regionId);
            this.regionId = regionId;
            return this;
        }

        /**
         * <p>The comparison direction.</p>
         * 
         * <strong>example:</strong>
         * <p>gt</p>
         */
        public Builder comparator(String comparator) {
            this.putQueryParameter("comparator", comparator);
            this.comparator = comparator;
            return this;
        }

        /**
         * <p>The detection condition configuration (V2, recommended).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;APM_SIMPLE_CONDITION&quot;,&quot;operator&quot;:&quot;GT&quot;,&quot;aggregate&quot;:&quot;AVG&quot;,&quot;thresholdList&quot;:[{&quot;severity&quot;:&quot;CRITICAL&quot;,&quot;threshold&quot;:1000}]}</p>
         */
        public Builder conditionConfig(String conditionConfig) {
            this.putQueryParameter("conditionConfig", conditionConfig);
            this.conditionConfig = conditionConfig;
            return this;
        }

        /**
         * <p>The applicable data source types: APM_DS and PROMETHEUS_DS.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;PROMETHEUS_DS&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;,&quot;instanceId&quot;:&quot;prom-xxxxxxx&quot;}</p>
         */
        public Builder datasource(String datasource) {
            this.putQueryParameter("datasource", datasource);
            this.datasource = datasource;
            return this;
        }

        /**
         * <p>The datasource config (V2, recommended).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;APM&quot;,&quot;regionId&quot;:&quot;cn-hangzhou&quot;}</p>
         */
        public Builder datasourceConfig(String datasourceConfig) {
            this.putQueryParameter("datasourceConfig", datasourceConfig);
            this.datasourceConfig = datasourceConfig;
            return this;
        }

        /**
         * <p>The threshold direction.</p>
         * 
         * <strong>example:</strong>
         * <p>upper</p>
         */
        public Builder direction(String direction) {
            this.putQueryParameter("direction", direction);
            this.direction = direction;
            return this;
        }

        /**
         * <p>The end timestamp of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>1790000187</p>
         */
        public Builder endTime(Long endTime) {
            this.putQueryParameter("endTime", endTime);
            this.endTime = endTime;
            return this;
        }

        /**
         * <p>The forecast horizon in seconds for the baseline preview.</p>
         * 
         * <strong>example:</strong>
         * <p>21600</p>
         */
        public Builder forecastHorizonSecs(Integer forecastHorizonSecs) {
            this.putQueryParameter("forecastHorizonSecs", forecastHorizonSecs);
            this.forecastHorizonSecs = forecastHorizonSecs;
            return this;
        }

        /**
         * <p>The maximum number of time series returned during a standard curve preview.</p>
         * 
         * <strong>example:</strong>
         * <p>20</p>
         */
        public Builder limit(Integer limit) {
            this.putQueryParameter("limit", limit);
            this.limit = limit;
            return this;
        }

        /**
         * <p>The preview action.</p>
         * 
         * <strong>example:</strong>
         * <p>alertCountPreview</p>
         */
        public Builder previewAction(String previewAction) {
            this.putQueryParameter("previewAction", previewAction);
            this.previewAction = previewAction;
            return this;
        }

        /**
         * <p>The PromQL or custom query statement used to retrieve metric data.</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;PROMQL_QUERY&quot;,&quot;expr&quot;:&quot;sum(rate(container_cpu_usage_seconds_total[5m])) by (pod_name)&quot;,&quot;checkAfterDataComplete&quot;:true,&quot;duration&quot;:60}</p>
         */
        public Builder query(String query) {
            this.putQueryParameter("query", query);
            this.query = query;
            return this;
        }

        /**
         * <p>The query configuration (V2, recommended).</p>
         * 
         * <strong>example:</strong>
         * <p>{&quot;type&quot;:&quot;APM_MULTI_QUERY&quot;,&quot;serviceIdList&quot;:[&quot;svc-001&quot;],&quot;measureList&quot;:[{&quot;measureCode&quot;:&quot;responseTime&quot;,&quot;windowSecs&quot;:60,&quot;groupBy&quot;:[&quot;serviceName&quot;,&quot;endpoint&quot;]}]}</p>
         */
        public Builder queryConfig(String queryConfig) {
            this.putQueryParameter("queryConfig", queryConfig);
            this.queryConfig = queryConfig;
            return this;
        }

        /**
         * <p>The index of the multi-subquery.</p>
         * 
         * <strong>example:</strong>
         * <p>0</p>
         */
        public Builder queryIndex(Integer queryIndex) {
            this.putQueryParameter("queryIndex", queryIndex);
            this.queryIndex = queryIndex;
            return this;
        }

        /**
         * <p>The start timestamp of the query.</p>
         * 
         * <strong>example:</strong>
         * <p>1790000007</p>
         */
        public Builder startTime(Long startTime) {
            this.putQueryParameter("startTime", startTime);
            this.startTime = startTime;
            return this;
        }

        /**
         * <p>The playback threshold.</p>
         * 
         * <strong>example:</strong>
         * <p>1000</p>
         */
        public Builder threshold(Double threshold) {
            this.putQueryParameter("threshold", threshold);
            this.threshold = threshold;
            return this;
        }

        /**
         * <p>The workspace.</p>
         * 
         * <strong>example:</strong>
         * <p>default-cms-1654218***343050-cn-hangzhou</p>
         */
        public Builder workspace(String workspace) {
            this.putQueryParameter("workspace", workspace);
            this.workspace = workspace;
            return this;
        }

        @Override
        public DescribeMetricDataForAlertPreviewRequest build() {
            return new DescribeMetricDataForAlertPreviewRequest(this);
        } 

    } 

}
