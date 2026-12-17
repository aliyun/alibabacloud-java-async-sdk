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
 * {@link ListAlertMetricsResponseBody} extends {@link TeaModel}
 *
 * <p>ListAlertMetricsResponseBody</p>
 */
public class ListAlertMetricsResponseBody extends TeaModel {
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

    private ListAlertMetricsResponseBody(Builder builder) {
        this.data = builder.data;
        this.maxResults = builder.maxResults;
        this.nextToken = builder.nextToken;
        this.requestId = builder.requestId;
        this.totalCount = builder.totalCount;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static ListAlertMetricsResponseBody create() {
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

        private Builder(ListAlertMetricsResponseBody model) {
            this.data = model.data;
            this.maxResults = model.maxResults;
            this.nextToken = model.nextToken;
            this.requestId = model.requestId;
            this.totalCount = model.totalCount;
        } 

        /**
         * <p>The list of alert metrics.</p>
         */
        public Builder data(java.util.List<Data> data) {
            this.data = data;
            return this;
        }

        /**
         * <p>The maximum number of results to return.</p>
         * 
         * <strong>example:</strong>
         * <p>30</p>
         */
        public Builder maxResults(Integer maxResults) {
            this.maxResults = maxResults;
            return this;
        }

        /**
         * <p>The pagination token.</p>
         * 
         * <strong>example:</strong>
         * <p>2-1a2b-4cd5-8ef0-123456789abc</p>
         */
        public Builder nextToken(String nextToken) {
            this.nextToken = nextToken;
            return this;
        }

        /**
         * <p>The request ID.</p>
         * 
         * <strong>example:</strong>
         * <p>264C3E89-BE6E-5F82-A484-CE9C2196C7DC</p>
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

        public ListAlertMetricsResponseBody build() {
            return new ListAlertMetricsResponseBody(this);
        } 

    } 

    /**
     * 
     * {@link ListAlertMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertMetricsResponseBody</p>
     */
    public static class ExprTemplate extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("tpl")
        private String tpl;

        @com.aliyun.core.annotation.NameInMap("type")
        private String type;

        private ExprTemplate(Builder builder) {
            this.tpl = builder.tpl;
            this.type = builder.type;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static ExprTemplate create() {
            return builder().build();
        }

        /**
         * @return tpl
         */
        public String getTpl() {
            return this.tpl;
        }

        /**
         * @return type
         */
        public String getType() {
            return this.type;
        }

        public static final class Builder {
            private String tpl; 
            private String type; 

            private Builder() {
            } 

            private Builder(ExprTemplate model) {
                this.tpl = model.tpl;
                this.type = model.type;
            } 

            /**
             * <p>The PromQL template.</p>
             * 
             * <strong>example:</strong>
             * <p>sum(rate(container_cpu_usage_seconds_total[5m])) by (pod_name)</p>
             */
            public Builder tpl(String tpl) {
                this.tpl = tpl;
                return this;
            }

            /**
             * <p>The expression template type. Valid values: SIMPLE_EXPR_TPL and LOOP_JOIN_EXPR_TPL.</p>
             * 
             * <strong>example:</strong>
             * <p>SIMPLE_EXPR_TPL</p>
             */
            public Builder type(String type) {
                this.type = type;
                return this;
            }

            public ExprTemplate build() {
                return new ExprTemplate(this);
            } 

        } 

    }
    /**
     * 
     * {@link ListAlertMetricsResponseBody} extends {@link TeaModel}
     *
     * <p>ListAlertMetricsResponseBody</p>
     */
    public static class Data extends TeaModel {
        @com.aliyun.core.annotation.NameInMap("alertLevel")
        private String alertLevel;

        @com.aliyun.core.annotation.NameInMap("alertMessageCn")
        private String alertMessageCn;

        @com.aliyun.core.annotation.NameInMap("alertMessageEn")
        private String alertMessageEn;

        @com.aliyun.core.annotation.NameInMap("alertMetricId")
        private String alertMetricId;

        @com.aliyun.core.annotation.NameInMap("baseUnit")
        private String baseUnit;

        @com.aliyun.core.annotation.NameInMap("displayNameCn")
        private String displayNameCn;

        @com.aliyun.core.annotation.NameInMap("displayNameEn")
        private String displayNameEn;

        @com.aliyun.core.annotation.NameInMap("displayStatementCn")
        private String displayStatementCn;

        @com.aliyun.core.annotation.NameInMap("displayStatementEn")
        private String displayStatementEn;

        @com.aliyun.core.annotation.NameInMap("duration")
        private Long duration;

        @com.aliyun.core.annotation.NameInMap("exprTemplate")
        private ExprTemplate exprTemplate;

        @com.aliyun.core.annotation.NameInMap("extInfo")
        private java.util.Map<String, String> extInfo;

        @com.aliyun.core.annotation.NameInMap("filters")
        private java.util.List<AlertRuleAlertMetricFilterDef> filters;

        @com.aliyun.core.annotation.NameInMap("group")
        private String group;

        @com.aliyun.core.annotation.NameInMap("params")
        private java.util.List<AlertRuleAlertMetricParamDef> params;

        @com.aliyun.core.annotation.NameInMap("unitCn")
        private String unitCn;

        @com.aliyun.core.annotation.NameInMap("unitEn")
        private String unitEn;

        private Data(Builder builder) {
            this.alertLevel = builder.alertLevel;
            this.alertMessageCn = builder.alertMessageCn;
            this.alertMessageEn = builder.alertMessageEn;
            this.alertMetricId = builder.alertMetricId;
            this.baseUnit = builder.baseUnit;
            this.displayNameCn = builder.displayNameCn;
            this.displayNameEn = builder.displayNameEn;
            this.displayStatementCn = builder.displayStatementCn;
            this.displayStatementEn = builder.displayStatementEn;
            this.duration = builder.duration;
            this.exprTemplate = builder.exprTemplate;
            this.extInfo = builder.extInfo;
            this.filters = builder.filters;
            this.group = builder.group;
            this.params = builder.params;
            this.unitCn = builder.unitCn;
            this.unitEn = builder.unitEn;
        }

        public static Builder builder() {
            return new Builder();
        }

        public static Data create() {
            return builder().build();
        }

        /**
         * @return alertLevel
         */
        public String getAlertLevel() {
            return this.alertLevel;
        }

        /**
         * @return alertMessageCn
         */
        public String getAlertMessageCn() {
            return this.alertMessageCn;
        }

        /**
         * @return alertMessageEn
         */
        public String getAlertMessageEn() {
            return this.alertMessageEn;
        }

        /**
         * @return alertMetricId
         */
        public String getAlertMetricId() {
            return this.alertMetricId;
        }

        /**
         * @return baseUnit
         */
        public String getBaseUnit() {
            return this.baseUnit;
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
         * @return displayStatementCn
         */
        public String getDisplayStatementCn() {
            return this.displayStatementCn;
        }

        /**
         * @return displayStatementEn
         */
        public String getDisplayStatementEn() {
            return this.displayStatementEn;
        }

        /**
         * @return duration
         */
        public Long getDuration() {
            return this.duration;
        }

        /**
         * @return exprTemplate
         */
        public ExprTemplate getExprTemplate() {
            return this.exprTemplate;
        }

        /**
         * @return extInfo
         */
        public java.util.Map<String, String> getExtInfo() {
            return this.extInfo;
        }

        /**
         * @return filters
         */
        public java.util.List<AlertRuleAlertMetricFilterDef> getFilters() {
            return this.filters;
        }

        /**
         * @return group
         */
        public String getGroup() {
            return this.group;
        }

        /**
         * @return params
         */
        public java.util.List<AlertRuleAlertMetricParamDef> getParams() {
            return this.params;
        }

        /**
         * @return unitCn
         */
        public String getUnitCn() {
            return this.unitCn;
        }

        /**
         * @return unitEn
         */
        public String getUnitEn() {
            return this.unitEn;
        }

        public static final class Builder {
            private String alertLevel; 
            private String alertMessageCn; 
            private String alertMessageEn; 
            private String alertMetricId; 
            private String baseUnit; 
            private String displayNameCn; 
            private String displayNameEn; 
            private String displayStatementCn; 
            private String displayStatementEn; 
            private Long duration; 
            private ExprTemplate exprTemplate; 
            private java.util.Map<String, String> extInfo; 
            private java.util.List<AlertRuleAlertMetricFilterDef> filters; 
            private String group; 
            private java.util.List<AlertRuleAlertMetricParamDef> params; 
            private String unitCn; 
            private String unitEn; 

            private Builder() {
            } 

            private Builder(Data model) {
                this.alertLevel = model.alertLevel;
                this.alertMessageCn = model.alertMessageCn;
                this.alertMessageEn = model.alertMessageEn;
                this.alertMetricId = model.alertMetricId;
                this.baseUnit = model.baseUnit;
                this.displayNameCn = model.displayNameCn;
                this.displayNameEn = model.displayNameEn;
                this.displayStatementCn = model.displayStatementCn;
                this.displayStatementEn = model.displayStatementEn;
                this.duration = model.duration;
                this.exprTemplate = model.exprTemplate;
                this.extInfo = model.extInfo;
                this.filters = model.filters;
                this.group = model.group;
                this.params = model.params;
                this.unitCn = model.unitCn;
                this.unitEn = model.unitEn;
            } 

            /**
             * <p>The pre-filled level for the alert rule.</p>
             * 
             * <strong>example:</strong>
             * <p>CRITICAL</p>
             */
            public Builder alertLevel(String alertLevel) {
                this.alertLevel = alertLevel;
                return this;
            }

            /**
             * <p>The Chinese message template for the alert, which allows the frontend to pre-fill the message field when creating a rule.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU使用率超过{param} %</p>
             */
            public Builder alertMessageCn(String alertMessageCn) {
                this.alertMessageCn = alertMessageCn;
                return this;
            }

            /**
             * <p>The English message template for the alert, which allows the frontend to pre-fill the message field when creating a rule.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU usage exceeds {param}%</p>
             */
            public Builder alertMessageEn(String alertMessageEn) {
                this.alertMessageEn = alertMessageEn;
                return this;
            }

            /**
             * <p>The unique key of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>cpu.usage</p>
             */
            public Builder alertMetricId(String alertMetricId) {
                this.alertMetricId = alertMetricId;
                return this;
            }

            /**
             * <p>The unit used to describe the underlying data.</p>
             * 
             * <strong>example:</strong>
             * <p>seconds</p>
             */
            public Builder baseUnit(String baseUnit) {
                this.baseUnit = baseUnit;
                return this;
            }

            /**
             * <p>The Chinese display name.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU使用率</p>
             */
            public Builder displayNameCn(String displayNameCn) {
                this.displayNameCn = displayNameCn;
                return this;
            }

            /**
             * <p>The English display name.</p>
             * 
             * <strong>example:</strong>
             * <p>CPU Usage</p>
             */
            public Builder displayNameEn(String displayNameEn) {
                this.displayNameEn = displayNameEn;
                return this;
            }

            /**
             * <p>The Chinese condition description of the alert rule. The referenced param is rendered by the frontend as a user-fillable field.</p>
             * 
             * <strong>example:</strong>
             * <p>当CPU使用率大于{param}时触发告警</p>
             */
            public Builder displayStatementCn(String displayStatementCn) {
                this.displayStatementCn = displayStatementCn;
                return this;
            }

            /**
             * <p>The Chinese condition description of the alert rule. The referenced param is rendered by the frontend as a user-fillable field.</p>
             * 
             * <strong>example:</strong>
             * <p>Trigger when CPU usage exceeds {param}</p>
             */
            public Builder displayStatementEn(String displayStatementEn) {
                this.displayStatementEn = displayStatementEn;
                return this;
            }

            /**
             * <p>The data duration for the alert rule, in seconds.</p>
             * 
             * <strong>example:</strong>
             * <p>365</p>
             */
            public Builder duration(Long duration) {
                this.duration = duration;
                return this;
            }

            /**
             * <p>The query statement template.</p>
             */
            public Builder exprTemplate(ExprTemplate exprTemplate) {
                this.exprTemplate = exprTemplate;
                return this;
            }

            /**
             * <p>The extended properties related to business scenarios:</p>
             * <ul>
             * <li>previewPromContent: Used to generate preview charts. The PromQL for the preview chart can differ from the PromQL executed by the actual rule.</li>
             * <li>previewPromLabel: Used to generate label filter options in the preview chart.</li>
             * </ul>
             * 
             * <strong>example:</strong>
             * <p>{&quot;previewPromLabel&quot;:&quot;[]&quot;,&quot;previewPromContent&quot;:&quot;{&quot;previewPromQL&quot;:&quot;100 - avg by(instance, ecs_instance_id, ecs_instance_name, ecs_vpc_id, ecs_zone_id, region_id) (rate(node_cpu_seconds_total{mode=\&quot;idle\&quot;}[2m])) * 100 &quot;,&quot;unit&quot;:&quot;%&quot;,&quot;lines&quot;:[]}&quot;}</p>
             */
            public Builder extInfo(java.util.Map<String, String> extInfo) {
                this.extInfo = extInfo;
                return this;
            }

            /**
             * <p>The shared filter conditions for metrics under the group. Metrics automatically inherit these filter conditions without the need for redundant definitions at the metric level.</p>
             */
            public Builder filters(java.util.List<AlertRuleAlertMetricFilterDef> filters) {
                this.filters = filters;
                return this;
            }

            /**
             * <p>The key of the group to which the metric belongs.</p>
             * 
             * <strong>example:</strong>
             * <p>ecs</p>
             */
            public Builder group(String group) {
                this.group = group;
                return this;
            }

            /**
             * <p>The shared parameters under the group, which are automatically inherited by all metrics. Only read-only text type parameters can be defined at the group level.</p>
             * <ul>
             * <li>If a parameter value references other parameters, the referenced parameters must be defined first.</li>
             * </ul>
             */
            public Builder params(java.util.List<AlertRuleAlertMetricParamDef> params) {
                this.params = params;
                return this;
            }

            /**
             * <p>The Chinese unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>%</p>
             */
            public Builder unitCn(String unitCn) {
                this.unitCn = unitCn;
                return this;
            }

            /**
             * <p>The English unit of the metric.</p>
             * 
             * <strong>example:</strong>
             * <p>%</p>
             */
            public Builder unitEn(String unitEn) {
                this.unitEn = unitEn;
                return this;
            }

            public Data build() {
                return new Data(this);
            } 

        } 

    }
}
