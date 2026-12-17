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
 * {@link ListAlertMetricGroupsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertMetricGroupsResponseBody</p>
 */
public class ListAlertMetricGroupsResponseBody extends TeaModel {
    @com.aliyun.core.annotation.NameInMap("data")
    private java.util.List<Data> data;

    @com.aliyun.core.annotation.NameInMap("maxResults")
    private Integer maxResults;

    @com.aliyun.core.annotation.NameInMap("nextToken")
    private String nextToken;

    @com.aliyun.core.annotation.NameInMap("requestId")
    private String requestId;

    @com.aliyun.core.annotation.NameInMap("totalCount")
    private Integer totalCount;

    private ListAlertMetricGroupsResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertMetricGroupsResponseBody create() {
        return builder().build();
    }

    public Builder toBuilder() {
        return new Builder(this);
    }

    /**
     * @return data
     */
    public java.util.List<Data> getData() {
        return this.data;
    }

    /**
     * @return maxResults
     */
    public Integer getMaxResults() {
        return this.maxResults;
    }

    /**
     * @return nextToken
     */
    public String getNextToken() {
        return this.nextToken;
    }

    /**
     * @return requestId
     */
    public String getRequestId() {
        return this.requestId;
    }

    /**
     * @return totalCount
     */
    public Integer getTotalCount() {
        return this.totalCount;
    }

    public static final class Builder {
        private java.util.List<Data> data; 
        private Integer maxResults; 
        private String nextToken; 
        private String requestId; 
        private Integer totalCount; 

        private Builder() {
        } 

        private Builder(ListAlertMetricGroupsResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of alert metric groups.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>104</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>2-4b9f-4a24-9a70-3c1e5b7d2048</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>123123-3213-345-9941-345345345</p>
         */
        public Builder requestId(String requestId) {
            this.requestId = requestId;
            return this;
        }

        /**
         * <p>The total number of entries.</p>
         * 
         * <strong>example:</strong>
         * <p>66</p>
         */
        public Builder totalCount(Integer totalCount) {
            this.totalCount = totalCount;
            return this;
        }

        public ListAlertMetricGroupsResponseBody build() {
            return new ListAlertMetricGroupsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertMetricGroupsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertMetricGroupsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertMetricGroupId")
        private String alertMetricGroupId;

        @com.aliyun.core.annotation.NameInMap("datasourceTypes")
        private String datasourceTypes;

        @com.aliyun.core.annotation.NameInMap("descriptionCn")
        private String descriptionCn;

        @com.aliyun.core.annotation.NameInMap("descriptionEn")
        private String descriptionEn;

        @com.aliyun.core.annotation.NameInMap("displayNameCn")
        private String displayNameCn;

        @com.aliyun.core.annotation.NameInMap("displayNameEn")
        private String displayNameEn;

        @com.aliyun.core.annotation.NameInMap("filters")
        private java.util.List<AlertRuleAlertMetricFilterDef> filters;

        @com.aliyun.core.annotation.NameInMap("orderIndex")
        private Integer orderIndex;

        @com.aliyun.core.annotation.NameInMap("params")
        private java.util.List<AlertRuleAlertMetricParamDef> params;

        private Data(Builder builder) {
            this.alertMetricGroupId = builder.alertMetricGroupId;
            this.datasourceTypes = builder.datasourceTypes;
            this.descriptionCn = builder.descriptionCn;
            this.descriptionEn = builder.descriptionEn;
            this.displayNameCn = builder.displayNameCn;
            this.displayNameEn = builder.displayNameEn;
            this.filters = builder.filters;
            this.orderIndex = builder.orderIndex;
            this.params = builder.params;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertMetricGroupId
         */
        public String getAlertMetricGroupId() {
            return this.alertMetricGroupId;
        }

        /**
         * @return datasourceTypes
         */
        public String getDatasourceTypes() {
            return this.datasourceTypes;
        }

        /**
         * @return descriptionCn
         */
        public String getDescriptionCn() {
            return this.descriptionCn;
        }

        /**
         * @return descriptionEn
         */
        public String getDescriptionEn() {
            return this.descriptionEn;
        }

        /**
         * @return displayNameCn
         */
        public String getDisplayNameCn() {
            return this.displayNameCn;
        }

        /**
         * @return displayNameEn
         */
        public String getDisplayNameEn() {
            return this.displayNameEn;
        }

        /**
         * @return filters
         */
        public java.util.List<AlertRuleAlertMetricFilterDef> getFilters() {
            return this.filters;
        }

        /**
         * @return orderIndex
         */
        public Integer getOrderIndex() {
            return this.orderIndex;
        }

        /**
         * @return params
         */
        public java.util.List<AlertRuleAlertMetricParamDef> getParams() {
            return this.params;
        }

        public static final class Builder {
            private String alertMetricGroupId; 
            private String datasourceTypes; 
            private String descriptionCn; 
            private String descriptionEn; 
            private String displayNameCn; 
            private String displayNameEn; 
            private java.util.List<AlertRuleAlertMetricFilterDef> filters; 
            private Integer orderIndex; 
            private java.util.List<AlertRuleAlertMetricParamDef> params; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertMetricGroupId = model.alertMetricGroupId;
                this.datasourceTypes = model.datasourceTypes;
                this.descriptionCn = model.descriptionCn;
                this.descriptionEn = model.descriptionEn;
                this.displayNameCn = model.displayNameCn;
                this.displayNameEn = model.displayNameEn;
                this.filters = model.filters;
                this.orderIndex = model.orderIndex;
                this.params = model.params;
            } 

            /**
             * <p>The unique ID of the alert metric group. You can use a period (.) as a separator to distinguish the hierarchical structure.</p>
             * 
             * <strong>example:</strong>
             * <p>group-ecs</p>
             */
            public Builder alertMetricGroupId(String alertMetricGroupId) {
                this.alertMetricGroupId = alertMetricGroupId;
                return this;
            }

            /**
             * <p>The list of supported data source types.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs,rds,k8s</p>
             */
            public Builder datasourceTypes(String datasourceTypes) {
                this.datasourceTypes = datasourceTypes;
                return this;
            }

            /**
             * <p>The Chinese description.</p>
             * 
             * <strong>example:</strong>
             * <p>用于ECS实例CPU、内存等核心指标监控</p>
             */
            public Builder descriptionCn(String descriptionCn) {
                this.descriptionCn = descriptionCn;
                return this;
            }

            /**
             * <p>The English description.</p>
             * 
             * <strong>example:</strong>
             * <p>For monitoring CPU, memory and other core metrics of ECS instances</p>
             */
            public Builder descriptionEn(String descriptionEn) {
                this.descriptionEn = descriptionEn;
                return this;
            }

            /**
             * <p>The Chinese display name.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS instance monitoring</p>
             */
            public Builder displayNameCn(String displayNameCn) {
                this.displayNameCn = displayNameCn;
                return this;
            }

            /**
             * <p>The English display name.</p>
             * 
             * <strong>example:</strong>
             * <p>ECS Instance Monitoring</p>
             */
            public Builder displayNameEn(String displayNameEn) {
                this.displayNameEn = displayNameEn;
                return this;
            }

            /**
             * <p>The shared filters for metrics under the group. Metrics automatically inherit these filters without the need for redundant definitions at the metric level.</p>
             */
            public Builder filters(java.util.List<AlertRuleAlertMetricFilterDef> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The sort priority. A larger value indicates a higher priority among items at the same level.</p>
             * 
             * <strong>example:</strong>
             * <p>10</p>
             */
            public Builder orderIndex(Integer orderIndex) {
                this.orderIndex = orderIndex;
                return this;
            }

            /**
             * <p>The shared parameters for the group, which are automatically inherited by all metrics. Only read-only text parameters can be defined at the group level. If a parameter value references other parameters, the referenced parameters must be defined first.</p>
             */
            public Builder params(java.util.List<AlertRuleAlertMetricParamDef> params) {
                this.params = params;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
